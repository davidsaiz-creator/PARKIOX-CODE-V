package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.FotoEspacioAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.domain.FotoEspacio;
import co.edu.sena.parkiox.repository.FotoEspacioRepository;
import co.edu.sena.parkiox.service.FotoEspacioService;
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
 * Integration tests for the {@link FotoEspacioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FotoEspacioResourceIT {

    private static final String DEFAULT_URL_FOTO = "AAAAAAAAAA";
    private static final String UPDATED_URL_FOTO = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_SUBIDA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_SUBIDA = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/foto-espacios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FotoEspacioRepository fotoEspacioRepository;

    @Mock
    private FotoEspacioRepository fotoEspacioRepositoryMock;

    @Mock
    private FotoEspacioService fotoEspacioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFotoEspacioMockMvc;

    private FotoEspacio fotoEspacio;

    private FotoEspacio insertedFotoEspacio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FotoEspacio createEntity(EntityManager em) {
        FotoEspacio fotoEspacio = new FotoEspacio().urlFoto(DEFAULT_URL_FOTO).fechaSubida(DEFAULT_FECHA_SUBIDA);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        fotoEspacio.setEspacio(espacio);
        return fotoEspacio;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FotoEspacio createUpdatedEntity(EntityManager em) {
        FotoEspacio updatedFotoEspacio = new FotoEspacio().urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createUpdatedEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        updatedFotoEspacio.setEspacio(espacio);
        return updatedFotoEspacio;
    }

    @BeforeEach
    void initTest() {
        fotoEspacio = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedFotoEspacio != null) {
            fotoEspacioRepository.delete(insertedFotoEspacio);
            insertedFotoEspacio = null;
        }
    }

    @Test
    @Transactional
    void createFotoEspacio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FotoEspacio
        var returnedFotoEspacio = om.readValue(
            restFotoEspacioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoEspacio)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FotoEspacio.class
        );

        // Validate the FotoEspacio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFotoEspacioUpdatableFieldsEquals(returnedFotoEspacio, getPersistedFotoEspacio(returnedFotoEspacio));

        insertedFotoEspacio = returnedFotoEspacio;
    }

    @Test
    @Transactional
    void createFotoEspacioWithExistingId() throws Exception {
        // Create the FotoEspacio with an existing ID
        fotoEspacio.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFotoEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoEspacio)))
            .andExpect(status().isBadRequest());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkUrlFotoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fotoEspacio.setUrlFoto(null);

        // Create the FotoEspacio, which fails.

        restFotoEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoEspacio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaSubidaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fotoEspacio.setFechaSubida(null);

        // Create the FotoEspacio, which fails.

        restFotoEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoEspacio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFotoEspacios() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        // Get all the fotoEspacioList
        restFotoEspacioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fotoEspacio.getId().intValue())))
            .andExpect(jsonPath("$.[*].urlFoto").value(hasItem(DEFAULT_URL_FOTO)))
            .andExpect(jsonPath("$.[*].fechaSubida").value(hasItem(DEFAULT_FECHA_SUBIDA.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFotoEspaciosWithEagerRelationshipsIsEnabled() throws Exception {
        when(fotoEspacioServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFotoEspacioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fotoEspacioServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFotoEspaciosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fotoEspacioServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFotoEspacioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fotoEspacioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFotoEspacio() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        // Get the fotoEspacio
        restFotoEspacioMockMvc
            .perform(get(ENTITY_API_URL_ID, fotoEspacio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fotoEspacio.getId().intValue()))
            .andExpect(jsonPath("$.urlFoto").value(DEFAULT_URL_FOTO))
            .andExpect(jsonPath("$.fechaSubida").value(DEFAULT_FECHA_SUBIDA.toString()));
    }

    @Test
    @Transactional
    void getNonExistingFotoEspacio() throws Exception {
        // Get the fotoEspacio
        restFotoEspacioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFotoEspacio() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoEspacio
        FotoEspacio updatedFotoEspacio = fotoEspacioRepository.findById(fotoEspacio.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFotoEspacio are not directly saved in db
        em.detach(updatedFotoEspacio);
        updatedFotoEspacio.urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);

        restFotoEspacioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFotoEspacio.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFotoEspacio))
            )
            .andExpect(status().isOk());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFotoEspacioToMatchAllProperties(updatedFotoEspacio);
    }

    @Test
    @Transactional
    void putNonExistingFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fotoEspacio.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fotoEspacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fotoEspacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoEspacio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFotoEspacioWithPatch() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoEspacio using partial update
        FotoEspacio partialUpdatedFotoEspacio = new FotoEspacio();
        partialUpdatedFotoEspacio.setId(fotoEspacio.getId());

        partialUpdatedFotoEspacio.urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);

        restFotoEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFotoEspacio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFotoEspacio))
            )
            .andExpect(status().isOk());

        // Validate the FotoEspacio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFotoEspacioUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFotoEspacio, fotoEspacio),
            getPersistedFotoEspacio(fotoEspacio)
        );
    }

    @Test
    @Transactional
    void fullUpdateFotoEspacioWithPatch() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoEspacio using partial update
        FotoEspacio partialUpdatedFotoEspacio = new FotoEspacio();
        partialUpdatedFotoEspacio.setId(fotoEspacio.getId());

        partialUpdatedFotoEspacio.urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);

        restFotoEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFotoEspacio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFotoEspacio))
            )
            .andExpect(status().isOk());

        // Validate the FotoEspacio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFotoEspacioUpdatableFieldsEquals(partialUpdatedFotoEspacio, getPersistedFotoEspacio(partialUpdatedFotoEspacio));
    }

    @Test
    @Transactional
    void patchNonExistingFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fotoEspacio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fotoEspacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fotoEspacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFotoEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoEspacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoEspacioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fotoEspacio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FotoEspacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFotoEspacio() throws Exception {
        // Initialize the database
        insertedFotoEspacio = fotoEspacioRepository.saveAndFlush(fotoEspacio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fotoEspacio
        restFotoEspacioMockMvc
            .perform(delete(ENTITY_API_URL_ID, fotoEspacio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fotoEspacioRepository.count();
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

    protected FotoEspacio getPersistedFotoEspacio(FotoEspacio fotoEspacio) {
        return fotoEspacioRepository.findById(fotoEspacio.getId()).orElseThrow();
    }

    protected void assertPersistedFotoEspacioToMatchAllProperties(FotoEspacio expectedFotoEspacio) {
        assertFotoEspacioAllPropertiesEquals(expectedFotoEspacio, getPersistedFotoEspacio(expectedFotoEspacio));
    }

    protected void assertPersistedFotoEspacioToMatchUpdatableProperties(FotoEspacio expectedFotoEspacio) {
        assertFotoEspacioAllUpdatablePropertiesEquals(expectedFotoEspacio, getPersistedFotoEspacio(expectedFotoEspacio));
    }
}
