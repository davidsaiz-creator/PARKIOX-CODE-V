package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.ResenaAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Resena;
import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.ResenaRepository;
import co.edu.sena.parkiox.service.ResenaService;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link ResenaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ResenaResourceIT {

    private static final Integer DEFAULT_CALIFICACION = 1;
    private static final Integer UPDATED_CALIFICACION = 2;

    private static final String DEFAULT_COMENTARIO = "AAAAAAAAAA";
    private static final String UPDATED_COMENTARIO = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREADO_EN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREADO_EN = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/resenas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ResenaRepository resenaRepository;

    @Mock
    private ResenaRepository resenaRepositoryMock;

    @Mock
    private ResenaService resenaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restResenaMockMvc;

    private Resena resena;

    private Resena insertedResena;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Resena createEntity(EntityManager em) {
        Resena resena = new Resena().calificacion(DEFAULT_CALIFICACION).comentario(DEFAULT_COMENTARIO).creadoEn(DEFAULT_CREADO_EN);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        resena.setReserva(reserva);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        resena.setSitio(sitio);
        return resena;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Resena createUpdatedEntity(EntityManager em) {
        Resena updatedResena = new Resena().calificacion(UPDATED_CALIFICACION).comentario(UPDATED_COMENTARIO).creadoEn(UPDATED_CREADO_EN);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createUpdatedEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        updatedResena.setReserva(reserva);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createUpdatedEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        updatedResena.setSitio(sitio);
        return updatedResena;
    }

    @BeforeEach
    void initTest() {
        resena = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedResena != null) {
            resenaRepository.delete(insertedResena);
            insertedResena = null;
        }
    }

    @Test
    @Transactional
    void createResena() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Resena
        var returnedResena = om.readValue(
            restResenaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Resena.class
        );

        // Validate the Resena in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertResenaUpdatableFieldsEquals(returnedResena, getPersistedResena(returnedResena));

        insertedResena = returnedResena;
    }

    @Test
    @Transactional
    void createResenaWithExistingId() throws Exception {
        // Create the Resena with an existing ID
        resena.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restResenaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isBadRequest());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCalificacionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        resena.setCalificacion(null);

        // Create the Resena, which fails.

        restResenaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkComentarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        resena.setComentario(null);

        // Create the Resena, which fails.

        restResenaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreadoEnIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        resena.setCreadoEn(null);

        // Create the Resena, which fails.

        restResenaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllResenas() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        // Get all the resenaList
        restResenaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(resena.getId().intValue())))
            .andExpect(jsonPath("$.[*].calificacion").value(hasItem(DEFAULT_CALIFICACION)))
            .andExpect(jsonPath("$.[*].comentario").value(hasItem(DEFAULT_COMENTARIO)))
            .andExpect(jsonPath("$.[*].creadoEn").value(hasItem(DEFAULT_CREADO_EN.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllResenasWithEagerRelationshipsIsEnabled() throws Exception {
        when(resenaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restResenaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(resenaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllResenasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(resenaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restResenaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(resenaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getResena() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        // Get the resena
        restResenaMockMvc
            .perform(get(ENTITY_API_URL_ID, resena.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(resena.getId().intValue()))
            .andExpect(jsonPath("$.calificacion").value(DEFAULT_CALIFICACION))
            .andExpect(jsonPath("$.comentario").value(DEFAULT_COMENTARIO))
            .andExpect(jsonPath("$.creadoEn").value(DEFAULT_CREADO_EN.toString()));
    }

    @Test
    @Transactional
    void getNonExistingResena() throws Exception {
        // Get the resena
        restResenaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingResena() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the resena
        Resena updatedResena = resenaRepository.findById(resena.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedResena are not directly saved in db
        em.detach(updatedResena);
        updatedResena.calificacion(UPDATED_CALIFICACION).comentario(UPDATED_COMENTARIO).creadoEn(UPDATED_CREADO_EN);

        restResenaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedResena.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedResena))
            )
            .andExpect(status().isOk());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedResenaToMatchAllProperties(updatedResena);
    }

    @Test
    @Transactional
    void putNonExistingResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(put(ENTITY_API_URL_ID, resena.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isBadRequest());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(resena))
            )
            .andExpect(status().isBadRequest());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(resena)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateResenaWithPatch() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the resena using partial update
        Resena partialUpdatedResena = new Resena();
        partialUpdatedResena.setId(resena.getId());

        partialUpdatedResena.calificacion(UPDATED_CALIFICACION).creadoEn(UPDATED_CREADO_EN);

        restResenaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedResena.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedResena))
            )
            .andExpect(status().isOk());

        // Validate the Resena in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertResenaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedResena, resena), getPersistedResena(resena));
    }

    @Test
    @Transactional
    void fullUpdateResenaWithPatch() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the resena using partial update
        Resena partialUpdatedResena = new Resena();
        partialUpdatedResena.setId(resena.getId());

        partialUpdatedResena.calificacion(UPDATED_CALIFICACION).comentario(UPDATED_COMENTARIO).creadoEn(UPDATED_CREADO_EN);

        restResenaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedResena.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedResena))
            )
            .andExpect(status().isOk());

        // Validate the Resena in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertResenaUpdatableFieldsEquals(partialUpdatedResena, getPersistedResena(partialUpdatedResena));
    }

    @Test
    @Transactional
    void patchNonExistingResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, resena.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(resena))
            )
            .andExpect(status().isBadRequest());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(resena))
            )
            .andExpect(status().isBadRequest());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamResena() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        resena.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restResenaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(resena)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Resena in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteResena() throws Exception {
        // Initialize the database
        insertedResena = resenaRepository.saveAndFlush(resena);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the resena
        restResenaMockMvc
            .perform(delete(ENTITY_API_URL_ID, resena.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return resenaRepository.count();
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

    protected Resena getPersistedResena(Resena resena) {
        return resenaRepository.findById(resena.getId()).orElseThrow();
    }

    protected void assertPersistedResenaToMatchAllProperties(Resena expectedResena) {
        assertResenaAllPropertiesEquals(expectedResena, getPersistedResena(expectedResena));
    }

    protected void assertPersistedResenaToMatchUpdatableProperties(Resena expectedResena) {
        assertResenaAllUpdatablePropertiesEquals(expectedResena, getPersistedResena(expectedResena));
    }
}
