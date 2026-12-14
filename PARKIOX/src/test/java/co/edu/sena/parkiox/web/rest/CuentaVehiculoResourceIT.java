package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.CuentaVehiculoAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Cuenta;
import co.edu.sena.parkiox.domain.CuentaVehiculo;
import co.edu.sena.parkiox.domain.Vehiculo;
import co.edu.sena.parkiox.repository.CuentaVehiculoRepository;
import co.edu.sena.parkiox.service.CuentaVehiculoService;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link CuentaVehiculoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CuentaVehiculoResourceIT {

    private static final String DEFAULT_COLOR = "AAAAAAAAAA";
    private static final String UPDATED_COLOR = "BBBBBBBBBB";

    private static final String DEFAULT_URL_TARJETA_PROPIEDAD = "AAAAAAAAAA";
    private static final String UPDATED_URL_TARJETA_PROPIEDAD = "BBBBBBBBBB";

    private static final String DEFAULT_URL_FOTO = "AAAAAAAAAA";
    private static final String UPDATED_URL_FOTO = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_REGISTRO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_REGISTRO = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/cuenta-vehiculos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CuentaVehiculoRepository cuentaVehiculoRepository;

    @Mock
    private CuentaVehiculoRepository cuentaVehiculoRepositoryMock;

    @Mock
    private CuentaVehiculoService cuentaVehiculoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCuentaVehiculoMockMvc;

    private CuentaVehiculo cuentaVehiculo;

    private CuentaVehiculo insertedCuentaVehiculo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CuentaVehiculo createEntity(EntityManager em) {
        CuentaVehiculo cuentaVehiculo = new CuentaVehiculo()
            .color(DEFAULT_COLOR)
            .urlTarjetaPropiedad(DEFAULT_URL_TARJETA_PROPIEDAD)
            .urlFoto(DEFAULT_URL_FOTO)
            .fechaRegistro(DEFAULT_FECHA_REGISTRO);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        cuentaVehiculo.setCuenta(cuenta);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        cuentaVehiculo.setVehiculo(vehiculo);
        return cuentaVehiculo;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CuentaVehiculo createUpdatedEntity(EntityManager em) {
        CuentaVehiculo updatedCuentaVehiculo = new CuentaVehiculo()
            .color(UPDATED_COLOR)
            .urlTarjetaPropiedad(UPDATED_URL_TARJETA_PROPIEDAD)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createUpdatedEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        updatedCuentaVehiculo.setCuenta(cuenta);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createUpdatedEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        updatedCuentaVehiculo.setVehiculo(vehiculo);
        return updatedCuentaVehiculo;
    }

    @BeforeEach
    void initTest() {
        cuentaVehiculo = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCuentaVehiculo != null) {
            cuentaVehiculoRepository.delete(insertedCuentaVehiculo);
            insertedCuentaVehiculo = null;
        }
    }

    @Test
    @Transactional
    void createCuentaVehiculo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CuentaVehiculo
        var returnedCuentaVehiculo = om.readValue(
            restCuentaVehiculoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CuentaVehiculo.class
        );

        // Validate the CuentaVehiculo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertCuentaVehiculoUpdatableFieldsEquals(returnedCuentaVehiculo, getPersistedCuentaVehiculo(returnedCuentaVehiculo));

        insertedCuentaVehiculo = returnedCuentaVehiculo;
    }

    @Test
    @Transactional
    void createCuentaVehiculoWithExistingId() throws Exception {
        // Create the CuentaVehiculo with an existing ID
        cuentaVehiculo.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCuentaVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isBadRequest());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkColorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cuentaVehiculo.setColor(null);

        // Create the CuentaVehiculo, which fails.

        restCuentaVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUrlFotoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cuentaVehiculo.setUrlFoto(null);

        // Create the CuentaVehiculo, which fails.

        restCuentaVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaRegistroIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cuentaVehiculo.setFechaRegistro(null);

        // Create the CuentaVehiculo, which fails.

        restCuentaVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCuentaVehiculos() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        // Get all the cuentaVehiculoList
        restCuentaVehiculoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(cuentaVehiculo.getId().intValue())))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].urlTarjetaPropiedad").value(hasItem(DEFAULT_URL_TARJETA_PROPIEDAD)))
            .andExpect(jsonPath("$.[*].urlFoto").value(hasItem(DEFAULT_URL_FOTO)))
            .andExpect(jsonPath("$.[*].fechaRegistro").value(hasItem(DEFAULT_FECHA_REGISTRO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCuentaVehiculosWithEagerRelationshipsIsEnabled() throws Exception {
        when(cuentaVehiculoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restCuentaVehiculoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(cuentaVehiculoServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCuentaVehiculosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(cuentaVehiculoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restCuentaVehiculoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(cuentaVehiculoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCuentaVehiculo() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        // Get the cuentaVehiculo
        restCuentaVehiculoMockMvc
            .perform(get(ENTITY_API_URL_ID, cuentaVehiculo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(cuentaVehiculo.getId().intValue()))
            .andExpect(jsonPath("$.color").value(DEFAULT_COLOR))
            .andExpect(jsonPath("$.urlTarjetaPropiedad").value(DEFAULT_URL_TARJETA_PROPIEDAD))
            .andExpect(jsonPath("$.urlFoto").value(DEFAULT_URL_FOTO))
            .andExpect(jsonPath("$.fechaRegistro").value(DEFAULT_FECHA_REGISTRO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCuentaVehiculo() throws Exception {
        // Get the cuentaVehiculo
        restCuentaVehiculoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCuentaVehiculo() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cuentaVehiculo
        CuentaVehiculo updatedCuentaVehiculo = cuentaVehiculoRepository.findById(cuentaVehiculo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCuentaVehiculo are not directly saved in db
        em.detach(updatedCuentaVehiculo);
        updatedCuentaVehiculo
            .color(UPDATED_COLOR)
            .urlTarjetaPropiedad(UPDATED_URL_TARJETA_PROPIEDAD)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);

        restCuentaVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedCuentaVehiculo.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedCuentaVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCuentaVehiculoToMatchAllProperties(updatedCuentaVehiculo);
    }

    @Test
    @Transactional
    void putNonExistingCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, cuentaVehiculo.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(cuentaVehiculo))
            )
            .andExpect(status().isBadRequest());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(cuentaVehiculo))
            )
            .andExpect(status().isBadRequest());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCuentaVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cuentaVehiculo using partial update
        CuentaVehiculo partialUpdatedCuentaVehiculo = new CuentaVehiculo();
        partialUpdatedCuentaVehiculo.setId(cuentaVehiculo.getId());

        partialUpdatedCuentaVehiculo
            .color(UPDATED_COLOR)
            .urlTarjetaPropiedad(UPDATED_URL_TARJETA_PROPIEDAD)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);

        restCuentaVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCuentaVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCuentaVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the CuentaVehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCuentaVehiculoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCuentaVehiculo, cuentaVehiculo),
            getPersistedCuentaVehiculo(cuentaVehiculo)
        );
    }

    @Test
    @Transactional
    void fullUpdateCuentaVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cuentaVehiculo using partial update
        CuentaVehiculo partialUpdatedCuentaVehiculo = new CuentaVehiculo();
        partialUpdatedCuentaVehiculo.setId(cuentaVehiculo.getId());

        partialUpdatedCuentaVehiculo
            .color(UPDATED_COLOR)
            .urlTarjetaPropiedad(UPDATED_URL_TARJETA_PROPIEDAD)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);

        restCuentaVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCuentaVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCuentaVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the CuentaVehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCuentaVehiculoUpdatableFieldsEquals(partialUpdatedCuentaVehiculo, getPersistedCuentaVehiculo(partialUpdatedCuentaVehiculo));
    }

    @Test
    @Transactional
    void patchNonExistingCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, cuentaVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(cuentaVehiculo))
            )
            .andExpect(status().isBadRequest());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(cuentaVehiculo))
            )
            .andExpect(status().isBadRequest());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCuentaVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cuentaVehiculo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCuentaVehiculoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(cuentaVehiculo)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CuentaVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCuentaVehiculo() throws Exception {
        // Initialize the database
        insertedCuentaVehiculo = cuentaVehiculoRepository.saveAndFlush(cuentaVehiculo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the cuentaVehiculo
        restCuentaVehiculoMockMvc
            .perform(delete(ENTITY_API_URL_ID, cuentaVehiculo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return cuentaVehiculoRepository.count();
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

    protected CuentaVehiculo getPersistedCuentaVehiculo(CuentaVehiculo cuentaVehiculo) {
        return cuentaVehiculoRepository.findById(cuentaVehiculo.getId()).orElseThrow();
    }

    protected void assertPersistedCuentaVehiculoToMatchAllProperties(CuentaVehiculo expectedCuentaVehiculo) {
        assertCuentaVehiculoAllPropertiesEquals(expectedCuentaVehiculo, getPersistedCuentaVehiculo(expectedCuentaVehiculo));
    }

    protected void assertPersistedCuentaVehiculoToMatchUpdatableProperties(CuentaVehiculo expectedCuentaVehiculo) {
        assertCuentaVehiculoAllUpdatablePropertiesEquals(expectedCuentaVehiculo, getPersistedCuentaVehiculo(expectedCuentaVehiculo));
    }
}
