package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.FotoSitioAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.FotoSitio;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.FotoSitioRepository;
import co.edu.sena.parkiox.service.FotoSitioService;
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
 * Integration tests for the {@link FotoSitioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FotoSitioResourceIT {

    private static final String DEFAULT_URL_FOTO = "AAAAAAAAAA";
    private static final String UPDATED_URL_FOTO = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_SUBIDA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_SUBIDA = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/foto-sitios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FotoSitioRepository fotoSitioRepository;

    @Mock
    private FotoSitioRepository fotoSitioRepositoryMock;

    @Mock
    private FotoSitioService fotoSitioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFotoSitioMockMvc;

    private FotoSitio fotoSitio;

    private FotoSitio insertedFotoSitio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FotoSitio createEntity(EntityManager em) {
        FotoSitio fotoSitio = new FotoSitio().urlFoto(DEFAULT_URL_FOTO).fechaSubida(DEFAULT_FECHA_SUBIDA);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        fotoSitio.setSitio(sitio);
        return fotoSitio;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FotoSitio createUpdatedEntity(EntityManager em) {
        FotoSitio updatedFotoSitio = new FotoSitio().urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createUpdatedEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        updatedFotoSitio.setSitio(sitio);
        return updatedFotoSitio;
    }

    @BeforeEach
    void initTest() {
        fotoSitio = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedFotoSitio != null) {
            fotoSitioRepository.delete(insertedFotoSitio);
            insertedFotoSitio = null;
        }
    }

    @Test
    @Transactional
    void createFotoSitio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FotoSitio
        var returnedFotoSitio = om.readValue(
            restFotoSitioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FotoSitio.class
        );

        // Validate the FotoSitio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFotoSitioUpdatableFieldsEquals(returnedFotoSitio, getPersistedFotoSitio(returnedFotoSitio));

        insertedFotoSitio = returnedFotoSitio;
    }

    @Test
    @Transactional
    void createFotoSitioWithExistingId() throws Exception {
        // Create the FotoSitio with an existing ID
        fotoSitio.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFotoSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio)))
            .andExpect(status().isBadRequest());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkUrlFotoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fotoSitio.setUrlFoto(null);

        // Create the FotoSitio, which fails.

        restFotoSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaSubidaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fotoSitio.setFechaSubida(null);

        // Create the FotoSitio, which fails.

        restFotoSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFotoSitios() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        // Get all the fotoSitioList
        restFotoSitioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fotoSitio.getId().intValue())))
            .andExpect(jsonPath("$.[*].urlFoto").value(hasItem(DEFAULT_URL_FOTO)))
            .andExpect(jsonPath("$.[*].fechaSubida").value(hasItem(DEFAULT_FECHA_SUBIDA.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFotoSitiosWithEagerRelationshipsIsEnabled() throws Exception {
        when(fotoSitioServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFotoSitioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fotoSitioServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFotoSitiosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fotoSitioServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFotoSitioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fotoSitioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFotoSitio() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        // Get the fotoSitio
        restFotoSitioMockMvc
            .perform(get(ENTITY_API_URL_ID, fotoSitio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fotoSitio.getId().intValue()))
            .andExpect(jsonPath("$.urlFoto").value(DEFAULT_URL_FOTO))
            .andExpect(jsonPath("$.fechaSubida").value(DEFAULT_FECHA_SUBIDA.toString()));
    }

    @Test
    @Transactional
    void getNonExistingFotoSitio() throws Exception {
        // Get the fotoSitio
        restFotoSitioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFotoSitio() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoSitio
        FotoSitio updatedFotoSitio = fotoSitioRepository.findById(fotoSitio.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFotoSitio are not directly saved in db
        em.detach(updatedFotoSitio);
        updatedFotoSitio.urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);

        restFotoSitioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFotoSitio.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFotoSitio))
            )
            .andExpect(status().isOk());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFotoSitioToMatchAllProperties(updatedFotoSitio);
    }

    @Test
    @Transactional
    void putNonExistingFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fotoSitio.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fotoSitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fotoSitio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFotoSitioWithPatch() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoSitio using partial update
        FotoSitio partialUpdatedFotoSitio = new FotoSitio();
        partialUpdatedFotoSitio.setId(fotoSitio.getId());

        partialUpdatedFotoSitio.urlFoto(UPDATED_URL_FOTO);

        restFotoSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFotoSitio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFotoSitio))
            )
            .andExpect(status().isOk());

        // Validate the FotoSitio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFotoSitioUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFotoSitio, fotoSitio),
            getPersistedFotoSitio(fotoSitio)
        );
    }

    @Test
    @Transactional
    void fullUpdateFotoSitioWithPatch() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fotoSitio using partial update
        FotoSitio partialUpdatedFotoSitio = new FotoSitio();
        partialUpdatedFotoSitio.setId(fotoSitio.getId());

        partialUpdatedFotoSitio.urlFoto(UPDATED_URL_FOTO).fechaSubida(UPDATED_FECHA_SUBIDA);

        restFotoSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFotoSitio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFotoSitio))
            )
            .andExpect(status().isOk());

        // Validate the FotoSitio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFotoSitioUpdatableFieldsEquals(partialUpdatedFotoSitio, getPersistedFotoSitio(partialUpdatedFotoSitio));
    }

    @Test
    @Transactional
    void patchNonExistingFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fotoSitio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fotoSitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fotoSitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFotoSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fotoSitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFotoSitioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fotoSitio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FotoSitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFotoSitio() throws Exception {
        // Initialize the database
        insertedFotoSitio = fotoSitioRepository.saveAndFlush(fotoSitio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fotoSitio
        restFotoSitioMockMvc
            .perform(delete(ENTITY_API_URL_ID, fotoSitio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fotoSitioRepository.count();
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

    protected FotoSitio getPersistedFotoSitio(FotoSitio fotoSitio) {
        return fotoSitioRepository.findById(fotoSitio.getId()).orElseThrow();
    }

    protected void assertPersistedFotoSitioToMatchAllProperties(FotoSitio expectedFotoSitio) {
        assertFotoSitioAllPropertiesEquals(expectedFotoSitio, getPersistedFotoSitio(expectedFotoSitio));
    }

    protected void assertPersistedFotoSitioToMatchUpdatableProperties(FotoSitio expectedFotoSitio) {
        assertFotoSitioAllUpdatablePropertiesEquals(expectedFotoSitio, getPersistedFotoSitio(expectedFotoSitio));
    }
}
