package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.TarifaAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.parkiox.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.domain.Tarifa;
import co.edu.sena.parkiox.domain.enumeration.TipoVehiculo;
import co.edu.sena.parkiox.repository.TarifaRepository;
import co.edu.sena.parkiox.service.TarifaService;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TarifaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TarifaResourceIT {

    private static final String DEFAULT_NOMBRE_TARIFA = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_TARIFA = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_VALOR = new BigDecimal(1);
    private static final BigDecimal UPDATED_VALOR = new BigDecimal(2);

    private static final String DEFAULT_ESTADO = "AAAAAAAAAA";
    private static final String UPDATED_ESTADO = "BBBBBBBBBB";

    private static final TipoVehiculo DEFAULT_TIPO_VEHICULO = TipoVehiculo.CARRO;
    private static final TipoVehiculo UPDATED_TIPO_VEHICULO = TipoVehiculo.MOTO;

    private static final String ENTITY_API_URL = "/api/tarifas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TarifaRepository tarifaRepository;

    @Mock
    private TarifaRepository tarifaRepositoryMock;

    @Mock
    private TarifaService tarifaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTarifaMockMvc;

    private Tarifa tarifa;

    private Tarifa insertedTarifa;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tarifa createEntity(EntityManager em) {
        Tarifa tarifa = new Tarifa()
            .nombreTarifa(DEFAULT_NOMBRE_TARIFA)
            .descripcion(DEFAULT_DESCRIPCION)
            .valor(DEFAULT_VALOR)
            .estado(DEFAULT_ESTADO)
            .tipoVehiculo(DEFAULT_TIPO_VEHICULO);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        tarifa.setSitio(sitio);
        return tarifa;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tarifa createUpdatedEntity(EntityManager em) {
        Tarifa updatedTarifa = new Tarifa()
            .nombreTarifa(UPDATED_NOMBRE_TARIFA)
            .descripcion(UPDATED_DESCRIPCION)
            .valor(UPDATED_VALOR)
            .estado(UPDATED_ESTADO)
            .tipoVehiculo(UPDATED_TIPO_VEHICULO);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createUpdatedEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        updatedTarifa.setSitio(sitio);
        return updatedTarifa;
    }

    @BeforeEach
    void initTest() {
        tarifa = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTarifa != null) {
            tarifaRepository.delete(insertedTarifa);
            insertedTarifa = null;
        }
    }

    @Test
    @Transactional
    void createTarifa() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Tarifa
        var returnedTarifa = om.readValue(
            restTarifaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Tarifa.class
        );

        // Validate the Tarifa in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTarifaUpdatableFieldsEquals(returnedTarifa, getPersistedTarifa(returnedTarifa));

        insertedTarifa = returnedTarifa;
    }

    @Test
    @Transactional
    void createTarifaWithExistingId() throws Exception {
        // Create the Tarifa with an existing ID
        tarifa.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreTarifaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tarifa.setNombreTarifa(null);

        // Create the Tarifa, which fails.

        restTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkValorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tarifa.setValor(null);

        // Create the Tarifa, which fails.

        restTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tarifa.setEstado(null);

        // Create the Tarifa, which fails.

        restTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoVehiculoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tarifa.setTipoVehiculo(null);

        // Create the Tarifa, which fails.

        restTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTarifas() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        // Get all the tarifaList
        restTarifaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tarifa.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombreTarifa").value(hasItem(DEFAULT_NOMBRE_TARIFA)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].valor").value(hasItem(sameNumber(DEFAULT_VALOR))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO)))
            .andExpect(jsonPath("$.[*].tipoVehiculo").value(hasItem(DEFAULT_TIPO_VEHICULO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTarifasWithEagerRelationshipsIsEnabled() throws Exception {
        when(tarifaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTarifaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tarifaServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTarifasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tarifaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTarifaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tarifaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTarifa() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        // Get the tarifa
        restTarifaMockMvc
            .perform(get(ENTITY_API_URL_ID, tarifa.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tarifa.getId().intValue()))
            .andExpect(jsonPath("$.nombreTarifa").value(DEFAULT_NOMBRE_TARIFA))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.valor").value(sameNumber(DEFAULT_VALOR)))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO))
            .andExpect(jsonPath("$.tipoVehiculo").value(DEFAULT_TIPO_VEHICULO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingTarifa() throws Exception {
        // Get the tarifa
        restTarifaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTarifa() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tarifa
        Tarifa updatedTarifa = tarifaRepository.findById(tarifa.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTarifa are not directly saved in db
        em.detach(updatedTarifa);
        updatedTarifa
            .nombreTarifa(UPDATED_NOMBRE_TARIFA)
            .descripcion(UPDATED_DESCRIPCION)
            .valor(UPDATED_VALOR)
            .estado(UPDATED_ESTADO)
            .tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restTarifaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTarifa.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTarifa))
            )
            .andExpect(status().isOk());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTarifaToMatchAllProperties(updatedTarifa);
    }

    @Test
    @Transactional
    void putNonExistingTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(put(ENTITY_API_URL_ID, tarifa.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isBadRequest());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTarifaWithPatch() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tarifa using partial update
        Tarifa partialUpdatedTarifa = new Tarifa();
        partialUpdatedTarifa.setId(tarifa.getId());

        partialUpdatedTarifa.valor(UPDATED_VALOR).tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTarifa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTarifa))
            )
            .andExpect(status().isOk());

        // Validate the Tarifa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTarifaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTarifa, tarifa), getPersistedTarifa(tarifa));
    }

    @Test
    @Transactional
    void fullUpdateTarifaWithPatch() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tarifa using partial update
        Tarifa partialUpdatedTarifa = new Tarifa();
        partialUpdatedTarifa.setId(tarifa.getId());

        partialUpdatedTarifa
            .nombreTarifa(UPDATED_NOMBRE_TARIFA)
            .descripcion(UPDATED_DESCRIPCION)
            .valor(UPDATED_VALOR)
            .estado(UPDATED_ESTADO)
            .tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTarifa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTarifa))
            )
            .andExpect(status().isOk());

        // Validate the Tarifa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTarifaUpdatableFieldsEquals(partialUpdatedTarifa, getPersistedTarifa(partialUpdatedTarifa));
    }

    @Test
    @Transactional
    void patchNonExistingTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tarifa.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTarifaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tarifa)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTarifa() throws Exception {
        // Initialize the database
        insertedTarifa = tarifaRepository.saveAndFlush(tarifa);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tarifa
        restTarifaMockMvc
            .perform(delete(ENTITY_API_URL_ID, tarifa.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tarifaRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Tarifa getPersistedTarifa(Tarifa tarifa) {
        return tarifaRepository.findById(tarifa.getId()).orElseThrow();
    }

    protected void assertPersistedTarifaToMatchAllProperties(Tarifa expectedTarifa) {
        assertTarifaAllPropertiesEquals(expectedTarifa, getPersistedTarifa(expectedTarifa));
    }

    protected void assertPersistedTarifaToMatchUpdatableProperties(Tarifa expectedTarifa) {
        assertTarifaAllUpdatablePropertiesEquals(expectedTarifa, getPersistedTarifa(expectedTarifa));
    }
}
