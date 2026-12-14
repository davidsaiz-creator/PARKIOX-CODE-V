package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.parkiox.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.domain.RegistroEntradaSalida;
import co.edu.sena.parkiox.domain.Tarifa;
import co.edu.sena.parkiox.domain.Vehiculo;
import co.edu.sena.parkiox.repository.RegistroEntradaSalidaRepository;
import co.edu.sena.parkiox.service.RegistroEntradaSalidaService;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link RegistroEntradaSalidaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RegistroEntradaSalidaResourceIT {

    private static final Instant DEFAULT_FECHA_HORA_ENTRADA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_ENTRADA = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_FECHA_HORA_SALIDA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_SALIDA = Instant.ofEpochMilli(1701813022529L);

    private static final BigDecimal DEFAULT_MONTO_COBRADO = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTO_COBRADO = new BigDecimal(2);

    private static final String ENTITY_API_URL = "/api/registro-entrada-salidas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RegistroEntradaSalidaRepository registroEntradaSalidaRepository;

    @Mock
    private RegistroEntradaSalidaRepository registroEntradaSalidaRepositoryMock;

    @Mock
    private RegistroEntradaSalidaService registroEntradaSalidaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRegistroEntradaSalidaMockMvc;

    private RegistroEntradaSalida registroEntradaSalida;

    private RegistroEntradaSalida insertedRegistroEntradaSalida;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RegistroEntradaSalida createEntity(EntityManager em) {
        RegistroEntradaSalida registroEntradaSalida = new RegistroEntradaSalida()
            .fechaHoraEntrada(DEFAULT_FECHA_HORA_ENTRADA)
            .fechaHoraSalida(DEFAULT_FECHA_HORA_SALIDA)
            .montoCobrado(DEFAULT_MONTO_COBRADO);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        registroEntradaSalida.setEspacio(espacio);
        // Add required entity
        Tarifa tarifa;
        if (TestUtil.findAll(em, Tarifa.class).isEmpty()) {
            tarifa = TarifaResourceIT.createEntity(em);
            em.persist(tarifa);
            em.flush();
        } else {
            tarifa = TestUtil.findAll(em, Tarifa.class).getFirst();
        }
        registroEntradaSalida.setTarifa(tarifa);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        registroEntradaSalida.setVehiculo(vehiculo);
        return registroEntradaSalida;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RegistroEntradaSalida createUpdatedEntity(EntityManager em) {
        RegistroEntradaSalida updatedRegistroEntradaSalida = new RegistroEntradaSalida()
            .fechaHoraEntrada(UPDATED_FECHA_HORA_ENTRADA)
            .fechaHoraSalida(UPDATED_FECHA_HORA_SALIDA)
            .montoCobrado(UPDATED_MONTO_COBRADO);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createUpdatedEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        updatedRegistroEntradaSalida.setEspacio(espacio);
        // Add required entity
        Tarifa tarifa;
        if (TestUtil.findAll(em, Tarifa.class).isEmpty()) {
            tarifa = TarifaResourceIT.createUpdatedEntity(em);
            em.persist(tarifa);
            em.flush();
        } else {
            tarifa = TestUtil.findAll(em, Tarifa.class).getFirst();
        }
        updatedRegistroEntradaSalida.setTarifa(tarifa);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createUpdatedEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        updatedRegistroEntradaSalida.setVehiculo(vehiculo);
        return updatedRegistroEntradaSalida;
    }

    @BeforeEach
    void initTest() {
        registroEntradaSalida = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRegistroEntradaSalida != null) {
            registroEntradaSalidaRepository.delete(insertedRegistroEntradaSalida);
            insertedRegistroEntradaSalida = null;
        }
    }

    @Test
    @Transactional
    void createRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RegistroEntradaSalida
        var returnedRegistroEntradaSalida = om.readValue(
            restRegistroEntradaSalidaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RegistroEntradaSalida.class
        );

        // Validate the RegistroEntradaSalida in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertRegistroEntradaSalidaUpdatableFieldsEquals(
            returnedRegistroEntradaSalida,
            getPersistedRegistroEntradaSalida(returnedRegistroEntradaSalida)
        );

        insertedRegistroEntradaSalida = returnedRegistroEntradaSalida;
    }

    @Test
    @Transactional
    void createRegistroEntradaSalidaWithExistingId() throws Exception {
        // Create the RegistroEntradaSalida with an existing ID
        registroEntradaSalida.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRegistroEntradaSalidaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isBadRequest());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaHoraEntradaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        registroEntradaSalida.setFechaHoraEntrada(null);

        // Create the RegistroEntradaSalida, which fails.

        restRegistroEntradaSalidaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaHoraSalidaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        registroEntradaSalida.setFechaHoraSalida(null);

        // Create the RegistroEntradaSalida, which fails.

        restRegistroEntradaSalidaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMontoCobradoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        registroEntradaSalida.setMontoCobrado(null);

        // Create the RegistroEntradaSalida, which fails.

        restRegistroEntradaSalidaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRegistroEntradaSalidas() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        // Get all the registroEntradaSalidaList
        restRegistroEntradaSalidaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(registroEntradaSalida.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaHoraEntrada").value(hasItem(DEFAULT_FECHA_HORA_ENTRADA.toString())))
            .andExpect(jsonPath("$.[*].fechaHoraSalida").value(hasItem(DEFAULT_FECHA_HORA_SALIDA.toString())))
            .andExpect(jsonPath("$.[*].montoCobrado").value(hasItem(sameNumber(DEFAULT_MONTO_COBRADO))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRegistroEntradaSalidasWithEagerRelationshipsIsEnabled() throws Exception {
        when(registroEntradaSalidaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRegistroEntradaSalidaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(registroEntradaSalidaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRegistroEntradaSalidasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(registroEntradaSalidaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRegistroEntradaSalidaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(registroEntradaSalidaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRegistroEntradaSalida() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        // Get the registroEntradaSalida
        restRegistroEntradaSalidaMockMvc
            .perform(get(ENTITY_API_URL_ID, registroEntradaSalida.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(registroEntradaSalida.getId().intValue()))
            .andExpect(jsonPath("$.fechaHoraEntrada").value(DEFAULT_FECHA_HORA_ENTRADA.toString()))
            .andExpect(jsonPath("$.fechaHoraSalida").value(DEFAULT_FECHA_HORA_SALIDA.toString()))
            .andExpect(jsonPath("$.montoCobrado").value(sameNumber(DEFAULT_MONTO_COBRADO)));
    }

    @Test
    @Transactional
    void getNonExistingRegistroEntradaSalida() throws Exception {
        // Get the registroEntradaSalida
        restRegistroEntradaSalidaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRegistroEntradaSalida() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the registroEntradaSalida
        RegistroEntradaSalida updatedRegistroEntradaSalida = registroEntradaSalidaRepository
            .findById(registroEntradaSalida.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedRegistroEntradaSalida are not directly saved in db
        em.detach(updatedRegistroEntradaSalida);
        updatedRegistroEntradaSalida
            .fechaHoraEntrada(UPDATED_FECHA_HORA_ENTRADA)
            .fechaHoraSalida(UPDATED_FECHA_HORA_SALIDA)
            .montoCobrado(UPDATED_MONTO_COBRADO);

        restRegistroEntradaSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedRegistroEntradaSalida.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedRegistroEntradaSalida))
            )
            .andExpect(status().isOk());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRegistroEntradaSalidaToMatchAllProperties(updatedRegistroEntradaSalida);
    }

    @Test
    @Transactional
    void putNonExistingRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, registroEntradaSalida.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(registroEntradaSalida))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(registroEntradaSalida))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRegistroEntradaSalidaWithPatch() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the registroEntradaSalida using partial update
        RegistroEntradaSalida partialUpdatedRegistroEntradaSalida = new RegistroEntradaSalida();
        partialUpdatedRegistroEntradaSalida.setId(registroEntradaSalida.getId());

        partialUpdatedRegistroEntradaSalida.fechaHoraSalida(UPDATED_FECHA_HORA_SALIDA);

        restRegistroEntradaSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRegistroEntradaSalida.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRegistroEntradaSalida))
            )
            .andExpect(status().isOk());

        // Validate the RegistroEntradaSalida in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRegistroEntradaSalidaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRegistroEntradaSalida, registroEntradaSalida),
            getPersistedRegistroEntradaSalida(registroEntradaSalida)
        );
    }

    @Test
    @Transactional
    void fullUpdateRegistroEntradaSalidaWithPatch() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the registroEntradaSalida using partial update
        RegistroEntradaSalida partialUpdatedRegistroEntradaSalida = new RegistroEntradaSalida();
        partialUpdatedRegistroEntradaSalida.setId(registroEntradaSalida.getId());

        partialUpdatedRegistroEntradaSalida
            .fechaHoraEntrada(UPDATED_FECHA_HORA_ENTRADA)
            .fechaHoraSalida(UPDATED_FECHA_HORA_SALIDA)
            .montoCobrado(UPDATED_MONTO_COBRADO);

        restRegistroEntradaSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRegistroEntradaSalida.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRegistroEntradaSalida))
            )
            .andExpect(status().isOk());

        // Validate the RegistroEntradaSalida in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRegistroEntradaSalidaUpdatableFieldsEquals(
            partialUpdatedRegistroEntradaSalida,
            getPersistedRegistroEntradaSalida(partialUpdatedRegistroEntradaSalida)
        );
    }

    @Test
    @Transactional
    void patchNonExistingRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, registroEntradaSalida.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(registroEntradaSalida))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(registroEntradaSalida))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRegistroEntradaSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        registroEntradaSalida.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegistroEntradaSalidaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(registroEntradaSalida)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RegistroEntradaSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRegistroEntradaSalida() throws Exception {
        // Initialize the database
        insertedRegistroEntradaSalida = registroEntradaSalidaRepository.saveAndFlush(registroEntradaSalida);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the registroEntradaSalida
        restRegistroEntradaSalidaMockMvc
            .perform(delete(ENTITY_API_URL_ID, registroEntradaSalida.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return registroEntradaSalidaRepository.count();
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

    protected RegistroEntradaSalida getPersistedRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        return registroEntradaSalidaRepository.findById(registroEntradaSalida.getId()).orElseThrow();
    }

    protected void assertPersistedRegistroEntradaSalidaToMatchAllProperties(RegistroEntradaSalida expectedRegistroEntradaSalida) {
        assertRegistroEntradaSalidaAllPropertiesEquals(
            expectedRegistroEntradaSalida,
            getPersistedRegistroEntradaSalida(expectedRegistroEntradaSalida)
        );
    }

    protected void assertPersistedRegistroEntradaSalidaToMatchUpdatableProperties(RegistroEntradaSalida expectedRegistroEntradaSalida) {
        assertRegistroEntradaSalidaAllUpdatablePropertiesEquals(
            expectedRegistroEntradaSalida,
            getPersistedRegistroEntradaSalida(expectedRegistroEntradaSalida)
        );
    }
}
