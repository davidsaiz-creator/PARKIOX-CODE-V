package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.FavoritoAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Favorito;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.domain.Usuario;
import co.edu.sena.parkiox.repository.FavoritoRepository;
import co.edu.sena.parkiox.service.FavoritoService;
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
 * Integration tests for the {@link FavoritoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FavoritoResourceIT {

    private static final Instant DEFAULT_GUARDADO_EN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_GUARDADO_EN = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/favoritos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Mock
    private FavoritoRepository favoritoRepositoryMock;

    @Mock
    private FavoritoService favoritoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFavoritoMockMvc;

    private Favorito favorito;

    private Favorito insertedFavorito;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Favorito createEntity(EntityManager em) {
        Favorito favorito = new Favorito().guardadoEn(DEFAULT_GUARDADO_EN);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        favorito.setSitio(sitio);
        // Add required entity
        Usuario usuario;
        if (TestUtil.findAll(em, Usuario.class).isEmpty()) {
            usuario = UsuarioResourceIT.createEntity();
            em.persist(usuario);
            em.flush();
        } else {
            usuario = TestUtil.findAll(em, Usuario.class).getFirst();
        }
        favorito.setUsuario(usuario);
        return favorito;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Favorito createUpdatedEntity(EntityManager em) {
        Favorito updatedFavorito = new Favorito().guardadoEn(UPDATED_GUARDADO_EN);
        // Add required entity
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            sitio = SitioResourceIT.createUpdatedEntity();
            em.persist(sitio);
            em.flush();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        updatedFavorito.setSitio(sitio);
        // Add required entity
        Usuario usuario;
        if (TestUtil.findAll(em, Usuario.class).isEmpty()) {
            usuario = UsuarioResourceIT.createUpdatedEntity();
            em.persist(usuario);
            em.flush();
        } else {
            usuario = TestUtil.findAll(em, Usuario.class).getFirst();
        }
        updatedFavorito.setUsuario(usuario);
        return updatedFavorito;
    }

    @BeforeEach
    void initTest() {
        favorito = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedFavorito != null) {
            favoritoRepository.delete(insertedFavorito);
            insertedFavorito = null;
        }
    }

    @Test
    @Transactional
    void createFavorito() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Favorito
        var returnedFavorito = om.readValue(
            restFavoritoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(favorito)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Favorito.class
        );

        // Validate the Favorito in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFavoritoUpdatableFieldsEquals(returnedFavorito, getPersistedFavorito(returnedFavorito));

        insertedFavorito = returnedFavorito;
    }

    @Test
    @Transactional
    void createFavoritoWithExistingId() throws Exception {
        // Create the Favorito with an existing ID
        favorito.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFavoritoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(favorito)))
            .andExpect(status().isBadRequest());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkGuardadoEnIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        favorito.setGuardadoEn(null);

        // Create the Favorito, which fails.

        restFavoritoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(favorito)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFavoritos() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        // Get all the favoritoList
        restFavoritoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(favorito.getId().intValue())))
            .andExpect(jsonPath("$.[*].guardadoEn").value(hasItem(DEFAULT_GUARDADO_EN.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFavoritosWithEagerRelationshipsIsEnabled() throws Exception {
        when(favoritoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFavoritoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(favoritoServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFavoritosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(favoritoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restFavoritoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(favoritoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFavorito() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        // Get the favorito
        restFavoritoMockMvc
            .perform(get(ENTITY_API_URL_ID, favorito.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(favorito.getId().intValue()))
            .andExpect(jsonPath("$.guardadoEn").value(DEFAULT_GUARDADO_EN.toString()));
    }

    @Test
    @Transactional
    void getNonExistingFavorito() throws Exception {
        // Get the favorito
        restFavoritoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFavorito() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the favorito
        Favorito updatedFavorito = favoritoRepository.findById(favorito.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFavorito are not directly saved in db
        em.detach(updatedFavorito);
        updatedFavorito.guardadoEn(UPDATED_GUARDADO_EN);

        restFavoritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFavorito.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFavorito))
            )
            .andExpect(status().isOk());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFavoritoToMatchAllProperties(updatedFavorito);
    }

    @Test
    @Transactional
    void putNonExistingFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, favorito.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(favorito))
            )
            .andExpect(status().isBadRequest());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(favorito))
            )
            .andExpect(status().isBadRequest());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(favorito)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFavoritoWithPatch() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the favorito using partial update
        Favorito partialUpdatedFavorito = new Favorito();
        partialUpdatedFavorito.setId(favorito.getId());

        partialUpdatedFavorito.guardadoEn(UPDATED_GUARDADO_EN);

        restFavoritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFavorito.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFavorito))
            )
            .andExpect(status().isOk());

        // Validate the Favorito in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFavoritoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedFavorito, favorito), getPersistedFavorito(favorito));
    }

    @Test
    @Transactional
    void fullUpdateFavoritoWithPatch() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the favorito using partial update
        Favorito partialUpdatedFavorito = new Favorito();
        partialUpdatedFavorito.setId(favorito.getId());

        partialUpdatedFavorito.guardadoEn(UPDATED_GUARDADO_EN);

        restFavoritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFavorito.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFavorito))
            )
            .andExpect(status().isOk());

        // Validate the Favorito in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFavoritoUpdatableFieldsEquals(partialUpdatedFavorito, getPersistedFavorito(partialUpdatedFavorito));
    }

    @Test
    @Transactional
    void patchNonExistingFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, favorito.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(favorito))
            )
            .andExpect(status().isBadRequest());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(favorito))
            )
            .andExpect(status().isBadRequest());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFavorito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        favorito.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFavoritoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(favorito)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Favorito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFavorito() throws Exception {
        // Initialize the database
        insertedFavorito = favoritoRepository.saveAndFlush(favorito);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the favorito
        restFavoritoMockMvc
            .perform(delete(ENTITY_API_URL_ID, favorito.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return favoritoRepository.count();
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

    protected Favorito getPersistedFavorito(Favorito favorito) {
        return favoritoRepository.findById(favorito.getId()).orElseThrow();
    }

    protected void assertPersistedFavoritoToMatchAllProperties(Favorito expectedFavorito) {
        assertFavoritoAllPropertiesEquals(expectedFavorito, getPersistedFavorito(expectedFavorito));
    }

    protected void assertPersistedFavoritoToMatchUpdatableProperties(Favorito expectedFavorito) {
        assertFavoritoAllUpdatablePropertiesEquals(expectedFavorito, getPersistedFavorito(expectedFavorito));
    }
}
