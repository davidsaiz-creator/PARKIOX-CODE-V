package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.HorarioTarifaAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.HorarioTarifa;
import co.edu.sena.parkiox.domain.Tarifa;
import co.edu.sena.parkiox.domain.enumeration.DiaSemana;
import co.edu.sena.parkiox.repository.HorarioTarifaRepository;
import co.edu.sena.parkiox.service.HorarioTarifaService;
import jakarta.persistence.EntityManager;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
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
 * Integration tests for the {@link HorarioTarifaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HorarioTarifaResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final DiaSemana DEFAULT_DIA_SEMANA = DiaSemana.LUNES;
    private static final DiaSemana UPDATED_DIA_SEMANA = DiaSemana.MARTES;

    private static final LocalTime DEFAULT_HORA_INICIO = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_INICIO = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_HORA_FIN = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_FIN = LocalTime.MAX.withNano(0);

    private static final String ENTITY_API_URL = "/api/horario-tarifas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HorarioTarifaRepository horarioTarifaRepository;

    @Mock
    private HorarioTarifaRepository horarioTarifaRepositoryMock;

    @Mock
    private HorarioTarifaService horarioTarifaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHorarioTarifaMockMvc;

    private HorarioTarifa horarioTarifa;

    private HorarioTarifa insertedHorarioTarifa;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HorarioTarifa createEntity(EntityManager em) {
        HorarioTarifa horarioTarifa = new HorarioTarifa()
            .diaSemana(DEFAULT_DIA_SEMANA)
            .horaInicio(DEFAULT_HORA_INICIO)
            .horaFin(DEFAULT_HORA_FIN);
        // Add required entity
        Tarifa tarifa;
        if (TestUtil.findAll(em, Tarifa.class).isEmpty()) {
            tarifa = TarifaResourceIT.createEntity(em);
            em.persist(tarifa);
            em.flush();
        } else {
            tarifa = TestUtil.findAll(em, Tarifa.class).getFirst();
        }
        horarioTarifa.setTarifa(tarifa);
        return horarioTarifa;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HorarioTarifa createUpdatedEntity(EntityManager em) {
        HorarioTarifa updatedHorarioTarifa = new HorarioTarifa()
            .diaSemana(UPDATED_DIA_SEMANA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN);
        // Add required entity
        Tarifa tarifa;
        if (TestUtil.findAll(em, Tarifa.class).isEmpty()) {
            tarifa = TarifaResourceIT.createUpdatedEntity(em);
            em.persist(tarifa);
            em.flush();
        } else {
            tarifa = TestUtil.findAll(em, Tarifa.class).getFirst();
        }
        updatedHorarioTarifa.setTarifa(tarifa);
        return updatedHorarioTarifa;
    }

    @BeforeEach
    void initTest() {
        horarioTarifa = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHorarioTarifa != null) {
            horarioTarifaRepository.delete(insertedHorarioTarifa);
            insertedHorarioTarifa = null;
        }
    }

    @Test
    @Transactional
    void createHorarioTarifa() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HorarioTarifa
        var returnedHorarioTarifa = om.readValue(
            restHorarioTarifaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HorarioTarifa.class
        );

        // Validate the HorarioTarifa in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertHorarioTarifaUpdatableFieldsEquals(returnedHorarioTarifa, getPersistedHorarioTarifa(returnedHorarioTarifa));

        insertedHorarioTarifa = returnedHorarioTarifa;
    }

    @Test
    @Transactional
    void createHorarioTarifaWithExistingId() throws Exception {
        // Create the HorarioTarifa with an existing ID
        horarioTarifa.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHorarioTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isBadRequest());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDiaSemanaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioTarifa.setDiaSemana(null);

        // Create the HorarioTarifa, which fails.

        restHorarioTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioTarifa.setHoraInicio(null);

        // Create the HorarioTarifa, which fails.

        restHorarioTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraFinIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioTarifa.setHoraFin(null);

        // Create the HorarioTarifa, which fails.

        restHorarioTarifaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHorarioTarifas() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        // Get all the horarioTarifaList
        restHorarioTarifaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(horarioTarifa.getId().intValue())))
            .andExpect(jsonPath("$.[*].diaSemana").value(hasItem(DEFAULT_DIA_SEMANA.toString())))
            .andExpect(jsonPath("$.[*].horaInicio").value(hasItem(DEFAULT_HORA_INICIO.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].horaFin").value(hasItem(DEFAULT_HORA_FIN.format(LOCAL_DATE_TIME_FORMAT))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHorarioTarifasWithEagerRelationshipsIsEnabled() throws Exception {
        when(horarioTarifaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHorarioTarifaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(horarioTarifaServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHorarioTarifasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(horarioTarifaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHorarioTarifaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(horarioTarifaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHorarioTarifa() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        // Get the horarioTarifa
        restHorarioTarifaMockMvc
            .perform(get(ENTITY_API_URL_ID, horarioTarifa.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(horarioTarifa.getId().intValue()))
            .andExpect(jsonPath("$.diaSemana").value(DEFAULT_DIA_SEMANA.toString()))
            .andExpect(jsonPath("$.horaInicio").value(DEFAULT_HORA_INICIO.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.horaFin").value(DEFAULT_HORA_FIN.format(LOCAL_DATE_TIME_FORMAT)));
    }

    @Test
    @Transactional
    void getNonExistingHorarioTarifa() throws Exception {
        // Get the horarioTarifa
        restHorarioTarifaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHorarioTarifa() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioTarifa
        HorarioTarifa updatedHorarioTarifa = horarioTarifaRepository.findById(horarioTarifa.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHorarioTarifa are not directly saved in db
        em.detach(updatedHorarioTarifa);
        updatedHorarioTarifa.diaSemana(UPDATED_DIA_SEMANA).horaInicio(UPDATED_HORA_INICIO).horaFin(UPDATED_HORA_FIN);

        restHorarioTarifaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedHorarioTarifa.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedHorarioTarifa))
            )
            .andExpect(status().isOk());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHorarioTarifaToMatchAllProperties(updatedHorarioTarifa);
    }

    @Test
    @Transactional
    void putNonExistingHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, horarioTarifa.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(horarioTarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(horarioTarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHorarioTarifaWithPatch() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioTarifa using partial update
        HorarioTarifa partialUpdatedHorarioTarifa = new HorarioTarifa();
        partialUpdatedHorarioTarifa.setId(horarioTarifa.getId());

        partialUpdatedHorarioTarifa.diaSemana(UPDATED_DIA_SEMANA);

        restHorarioTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHorarioTarifa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHorarioTarifa))
            )
            .andExpect(status().isOk());

        // Validate the HorarioTarifa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHorarioTarifaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHorarioTarifa, horarioTarifa),
            getPersistedHorarioTarifa(horarioTarifa)
        );
    }

    @Test
    @Transactional
    void fullUpdateHorarioTarifaWithPatch() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioTarifa using partial update
        HorarioTarifa partialUpdatedHorarioTarifa = new HorarioTarifa();
        partialUpdatedHorarioTarifa.setId(horarioTarifa.getId());

        partialUpdatedHorarioTarifa.diaSemana(UPDATED_DIA_SEMANA).horaInicio(UPDATED_HORA_INICIO).horaFin(UPDATED_HORA_FIN);

        restHorarioTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHorarioTarifa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHorarioTarifa))
            )
            .andExpect(status().isOk());

        // Validate the HorarioTarifa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHorarioTarifaUpdatableFieldsEquals(partialUpdatedHorarioTarifa, getPersistedHorarioTarifa(partialUpdatedHorarioTarifa));
    }

    @Test
    @Transactional
    void patchNonExistingHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, horarioTarifa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(horarioTarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(horarioTarifa))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHorarioTarifa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioTarifa.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioTarifaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(horarioTarifa)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HorarioTarifa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHorarioTarifa() throws Exception {
        // Initialize the database
        insertedHorarioTarifa = horarioTarifaRepository.saveAndFlush(horarioTarifa);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the horarioTarifa
        restHorarioTarifaMockMvc
            .perform(delete(ENTITY_API_URL_ID, horarioTarifa.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return horarioTarifaRepository.count();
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

    protected HorarioTarifa getPersistedHorarioTarifa(HorarioTarifa horarioTarifa) {
        return horarioTarifaRepository.findById(horarioTarifa.getId()).orElseThrow();
    }

    protected void assertPersistedHorarioTarifaToMatchAllProperties(HorarioTarifa expectedHorarioTarifa) {
        assertHorarioTarifaAllPropertiesEquals(expectedHorarioTarifa, getPersistedHorarioTarifa(expectedHorarioTarifa));
    }

    protected void assertPersistedHorarioTarifaToMatchUpdatableProperties(HorarioTarifa expectedHorarioTarifa) {
        assertHorarioTarifaAllUpdatablePropertiesEquals(expectedHorarioTarifa, getPersistedHorarioTarifa(expectedHorarioTarifa));
    }
}
