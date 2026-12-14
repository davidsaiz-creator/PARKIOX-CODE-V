package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.HistorialAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Historial;
import co.edu.sena.parkiox.domain.RegistroEntradaSalida;
import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.domain.Usuario;
import co.edu.sena.parkiox.repository.HistorialRepository;
import co.edu.sena.parkiox.service.HistorialService;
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
 * Integration tests for the {@link HistorialResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HistorialResourceIT {

    private static final Instant DEFAULT_CREADO_EN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREADO_EN = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_ENTRADA_REAL = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ENTRADA_REAL = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_SALIDA_REAL = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_SALIDA_REAL = Instant.ofEpochMilli(1701813022529L);

    private static final String DEFAULT_METODO_ACCESO = "AAAAAAAAAA";
    private static final String UPDATED_METODO_ACCESO = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/historials";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HistorialRepository historialRepository;

    @Mock
    private HistorialRepository historialRepositoryMock;

    @Mock
    private HistorialService historialServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHistorialMockMvc;

    private Historial historial;

    private Historial insertedHistorial;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Historial createEntity(EntityManager em) {
        Historial historial = new Historial()
            .creadoEn(DEFAULT_CREADO_EN)
            .entradaReal(DEFAULT_ENTRADA_REAL)
            .salidaReal(DEFAULT_SALIDA_REAL)
            .metodoAcceso(DEFAULT_METODO_ACCESO)
            .observaciones(DEFAULT_OBSERVACIONES);
        // Add required entity
        RegistroEntradaSalida registroEntradaSalida;
        if (TestUtil.findAll(em, RegistroEntradaSalida.class).isEmpty()) {
            registroEntradaSalida = RegistroEntradaSalidaResourceIT.createEntity(em);
            em.persist(registroEntradaSalida);
            em.flush();
        } else {
            registroEntradaSalida = TestUtil.findAll(em, RegistroEntradaSalida.class).getFirst();
        }
        historial.setRegistroEntradaSalida(registroEntradaSalida);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        historial.setReserva(reserva);
        // Add required entity
        Usuario usuario;
        if (TestUtil.findAll(em, Usuario.class).isEmpty()) {
            usuario = UsuarioResourceIT.createEntity();
            em.persist(usuario);
            em.flush();
        } else {
            usuario = TestUtil.findAll(em, Usuario.class).getFirst();
        }
        historial.setUsuario(usuario);
        return historial;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Historial createUpdatedEntity(EntityManager em) {
        Historial updatedHistorial = new Historial()
            .creadoEn(UPDATED_CREADO_EN)
            .entradaReal(UPDATED_ENTRADA_REAL)
            .salidaReal(UPDATED_SALIDA_REAL)
            .metodoAcceso(UPDATED_METODO_ACCESO)
            .observaciones(UPDATED_OBSERVACIONES);
        // Add required entity
        RegistroEntradaSalida registroEntradaSalida;
        if (TestUtil.findAll(em, RegistroEntradaSalida.class).isEmpty()) {
            registroEntradaSalida = RegistroEntradaSalidaResourceIT.createUpdatedEntity(em);
            em.persist(registroEntradaSalida);
            em.flush();
        } else {
            registroEntradaSalida = TestUtil.findAll(em, RegistroEntradaSalida.class).getFirst();
        }
        updatedHistorial.setRegistroEntradaSalida(registroEntradaSalida);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createUpdatedEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        updatedHistorial.setReserva(reserva);
        // Add required entity
        Usuario usuario;
        if (TestUtil.findAll(em, Usuario.class).isEmpty()) {
            usuario = UsuarioResourceIT.createUpdatedEntity();
            em.persist(usuario);
            em.flush();
        } else {
            usuario = TestUtil.findAll(em, Usuario.class).getFirst();
        }
        updatedHistorial.setUsuario(usuario);
        return updatedHistorial;
    }

    @BeforeEach
    void initTest() {
        historial = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHistorial != null) {
            historialRepository.delete(insertedHistorial);
            insertedHistorial = null;
        }
    }

    @Test
    @Transactional
    void createHistorial() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Historial
        var returnedHistorial = om.readValue(
            restHistorialMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Historial.class
        );

        // Validate the Historial in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertHistorialUpdatableFieldsEquals(returnedHistorial, getPersistedHistorial(returnedHistorial));

        insertedHistorial = returnedHistorial;
    }

    @Test
    @Transactional
    void createHistorialWithExistingId() throws Exception {
        // Create the Historial with an existing ID
        historial.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHistorialMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
            .andExpect(status().isBadRequest());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCreadoEnIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        historial.setCreadoEn(null);

        // Create the Historial, which fails.

        restHistorialMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntradaRealIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        historial.setEntradaReal(null);

        // Create the Historial, which fails.

        restHistorialMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSalidaRealIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        historial.setSalidaReal(null);

        // Create the Historial, which fails.

        restHistorialMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHistorials() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        // Get all the historialList
        restHistorialMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(historial.getId().intValue())))
            .andExpect(jsonPath("$.[*].creadoEn").value(hasItem(DEFAULT_CREADO_EN.toString())))
            .andExpect(jsonPath("$.[*].entradaReal").value(hasItem(DEFAULT_ENTRADA_REAL.toString())))
            .andExpect(jsonPath("$.[*].salidaReal").value(hasItem(DEFAULT_SALIDA_REAL.toString())))
            .andExpect(jsonPath("$.[*].metodoAcceso").value(hasItem(DEFAULT_METODO_ACCESO)))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialsWithEagerRelationshipsIsEnabled() throws Exception {
        when(historialServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHistorialMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(historialServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(historialServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHistorialMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(historialRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHistorial() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        // Get the historial
        restHistorialMockMvc
            .perform(get(ENTITY_API_URL_ID, historial.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(historial.getId().intValue()))
            .andExpect(jsonPath("$.creadoEn").value(DEFAULT_CREADO_EN.toString()))
            .andExpect(jsonPath("$.entradaReal").value(DEFAULT_ENTRADA_REAL.toString()))
            .andExpect(jsonPath("$.salidaReal").value(DEFAULT_SALIDA_REAL.toString()))
            .andExpect(jsonPath("$.metodoAcceso").value(DEFAULT_METODO_ACCESO))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES));
    }

    @Test
    @Transactional
    void getNonExistingHistorial() throws Exception {
        // Get the historial
        restHistorialMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHistorial() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historial
        Historial updatedHistorial = historialRepository.findById(historial.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHistorial are not directly saved in db
        em.detach(updatedHistorial);
        updatedHistorial
            .creadoEn(UPDATED_CREADO_EN)
            .entradaReal(UPDATED_ENTRADA_REAL)
            .salidaReal(UPDATED_SALIDA_REAL)
            .metodoAcceso(UPDATED_METODO_ACCESO)
            .observaciones(UPDATED_OBSERVACIONES);

        restHistorialMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedHistorial.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedHistorial))
            )
            .andExpect(status().isOk());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHistorialToMatchAllProperties(updatedHistorial);
    }

    @Test
    @Transactional
    void putNonExistingHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(
                put(ENTITY_API_URL_ID, historial.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial))
            )
            .andExpect(status().isBadRequest());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historial))
            )
            .andExpect(status().isBadRequest());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historial)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHistorialWithPatch() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historial using partial update
        Historial partialUpdatedHistorial = new Historial();
        partialUpdatedHistorial.setId(historial.getId());

        partialUpdatedHistorial.creadoEn(UPDATED_CREADO_EN).salidaReal(UPDATED_SALIDA_REAL);

        restHistorialMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorial.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorial))
            )
            .andExpect(status().isOk());

        // Validate the Historial in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHistorial, historial),
            getPersistedHistorial(historial)
        );
    }

    @Test
    @Transactional
    void fullUpdateHistorialWithPatch() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historial using partial update
        Historial partialUpdatedHistorial = new Historial();
        partialUpdatedHistorial.setId(historial.getId());

        partialUpdatedHistorial
            .creadoEn(UPDATED_CREADO_EN)
            .entradaReal(UPDATED_ENTRADA_REAL)
            .salidaReal(UPDATED_SALIDA_REAL)
            .metodoAcceso(UPDATED_METODO_ACCESO)
            .observaciones(UPDATED_OBSERVACIONES);

        restHistorialMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorial.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorial))
            )
            .andExpect(status().isOk());

        // Validate the Historial in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialUpdatableFieldsEquals(partialUpdatedHistorial, getPersistedHistorial(partialUpdatedHistorial));
    }

    @Test
    @Transactional
    void patchNonExistingHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, historial.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historial))
            )
            .andExpect(status().isBadRequest());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historial))
            )
            .andExpect(status().isBadRequest());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHistorial() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historial.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(historial)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Historial in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHistorial() throws Exception {
        // Initialize the database
        insertedHistorial = historialRepository.saveAndFlush(historial);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the historial
        restHistorialMockMvc
            .perform(delete(ENTITY_API_URL_ID, historial.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return historialRepository.count();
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

    protected Historial getPersistedHistorial(Historial historial) {
        return historialRepository.findById(historial.getId()).orElseThrow();
    }

    protected void assertPersistedHistorialToMatchAllProperties(Historial expectedHistorial) {
        assertHistorialAllPropertiesEquals(expectedHistorial, getPersistedHistorial(expectedHistorial));
    }

    protected void assertPersistedHistorialToMatchUpdatableProperties(Historial expectedHistorial) {
        assertHistorialAllUpdatablePropertiesEquals(expectedHistorial, getPersistedHistorial(expectedHistorial));
    }
}
