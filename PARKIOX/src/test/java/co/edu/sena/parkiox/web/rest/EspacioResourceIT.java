package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.EspacioAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.parkiox.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.domain.enumeration.TipoVehiculo;
import co.edu.sena.parkiox.repository.EspacioRepository;
import co.edu.sena.parkiox.service.EspacioService;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link EspacioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EspacioResourceIT {

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_LARGO = new BigDecimal(1);
    private static final BigDecimal UPDATED_LARGO = new BigDecimal(2);
    private static final BigDecimal SMALLER_LARGO = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ANCHO = new BigDecimal(1);
    private static final BigDecimal UPDATED_ANCHO = new BigDecimal(2);
    private static final BigDecimal SMALLER_ANCHO = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ALTURA_MAXIMA = new BigDecimal(1);
    private static final BigDecimal UPDATED_ALTURA_MAXIMA = new BigDecimal(2);
    private static final BigDecimal SMALLER_ALTURA_MAXIMA = new BigDecimal(1 - 1);

    private static final TipoVehiculo DEFAULT_TIPO_VEHICULO = TipoVehiculo.CARRO;
    private static final TipoVehiculo UPDATED_TIPO_VEHICULO = TipoVehiculo.MOTO;

    private static final String ENTITY_API_URL = "/api/espacios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EspacioRepository espacioRepository;

    @Mock
    private EspacioRepository espacioRepositoryMock;

    @Mock
    private EspacioService espacioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEspacioMockMvc;

    private Espacio espacio;

    private Espacio insertedEspacio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Espacio createEntity(EntityManager em) {
        Espacio espacio = new Espacio()
            .numero(DEFAULT_NUMERO)
            .largo(DEFAULT_LARGO)
            .ancho(DEFAULT_ANCHO)
            .alturaMaxima(DEFAULT_ALTURA_MAXIMA)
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
        espacio.setSitio(sitio);
        return espacio;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Espacio createUpdatedEntity(EntityManager em) {
        Espacio updatedEspacio = new Espacio()
            .numero(UPDATED_NUMERO)
            .largo(UPDATED_LARGO)
            .ancho(UPDATED_ANCHO)
            .alturaMaxima(UPDATED_ALTURA_MAXIMA)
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
        updatedEspacio.setSitio(sitio);
        return updatedEspacio;
    }

    @BeforeEach
    void initTest() {
        espacio = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedEspacio != null) {
            espacioRepository.delete(insertedEspacio);
            insertedEspacio = null;
        }
    }

    @Test
    @Transactional
    void createEspacio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Espacio
        var returnedEspacio = om.readValue(
            restEspacioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Espacio.class
        );

        // Validate the Espacio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertEspacioUpdatableFieldsEquals(returnedEspacio, getPersistedEspacio(returnedEspacio));

        insertedEspacio = returnedEspacio;
    }

    @Test
    @Transactional
    void createEspacioWithExistingId() throws Exception {
        // Create the Espacio with an existing ID
        espacio.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isBadRequest());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNumeroIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        espacio.setNumero(null);

        // Create the Espacio, which fails.

        restEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoVehiculoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        espacio.setTipoVehiculo(null);

        // Create the Espacio, which fails.

        restEspacioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllEspacios() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(espacio.getId().intValue())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO)))
            .andExpect(jsonPath("$.[*].largo").value(hasItem(sameNumber(DEFAULT_LARGO))))
            .andExpect(jsonPath("$.[*].ancho").value(hasItem(sameNumber(DEFAULT_ANCHO))))
            .andExpect(jsonPath("$.[*].alturaMaxima").value(hasItem(sameNumber(DEFAULT_ALTURA_MAXIMA))))
            .andExpect(jsonPath("$.[*].tipoVehiculo").value(hasItem(DEFAULT_TIPO_VEHICULO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEspaciosWithEagerRelationshipsIsEnabled() throws Exception {
        when(espacioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEspacioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(espacioServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEspaciosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(espacioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEspacioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(espacioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEspacio() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get the espacio
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL_ID, espacio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(espacio.getId().intValue()))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO))
            .andExpect(jsonPath("$.largo").value(sameNumber(DEFAULT_LARGO)))
            .andExpect(jsonPath("$.ancho").value(sameNumber(DEFAULT_ANCHO)))
            .andExpect(jsonPath("$.alturaMaxima").value(sameNumber(DEFAULT_ALTURA_MAXIMA)))
            .andExpect(jsonPath("$.tipoVehiculo").value(DEFAULT_TIPO_VEHICULO.toString()));
    }

    @Test
    @Transactional
    void getEspaciosByIdFiltering() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        Long id = espacio.getId();

        defaultEspacioFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEspacioFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEspacioFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEspaciosByNumeroIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where numero equals to
        defaultEspacioFiltering("numero.equals=" + DEFAULT_NUMERO, "numero.equals=" + UPDATED_NUMERO);
    }

    @Test
    @Transactional
    void getAllEspaciosByNumeroIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where numero in
        defaultEspacioFiltering("numero.in=" + DEFAULT_NUMERO + "," + UPDATED_NUMERO, "numero.in=" + UPDATED_NUMERO);
    }

    @Test
    @Transactional
    void getAllEspaciosByNumeroIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where numero is not null
        defaultEspacioFiltering("numero.specified=true", "numero.specified=false");
    }

    @Test
    @Transactional
    void getAllEspaciosByNumeroContainsSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where numero contains
        defaultEspacioFiltering("numero.contains=" + DEFAULT_NUMERO, "numero.contains=" + UPDATED_NUMERO);
    }

    @Test
    @Transactional
    void getAllEspaciosByNumeroNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where numero does not contain
        defaultEspacioFiltering("numero.doesNotContain=" + UPDATED_NUMERO, "numero.doesNotContain=" + DEFAULT_NUMERO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo equals to
        defaultEspacioFiltering("largo.equals=" + DEFAULT_LARGO, "largo.equals=" + UPDATED_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo in
        defaultEspacioFiltering("largo.in=" + DEFAULT_LARGO + "," + UPDATED_LARGO, "largo.in=" + UPDATED_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo is not null
        defaultEspacioFiltering("largo.specified=true", "largo.specified=false");
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo is greater than or equal to
        defaultEspacioFiltering("largo.greaterThanOrEqual=" + DEFAULT_LARGO, "largo.greaterThanOrEqual=" + UPDATED_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo is less than or equal to
        defaultEspacioFiltering("largo.lessThanOrEqual=" + DEFAULT_LARGO, "largo.lessThanOrEqual=" + SMALLER_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo is less than
        defaultEspacioFiltering("largo.lessThan=" + UPDATED_LARGO, "largo.lessThan=" + DEFAULT_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByLargoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where largo is greater than
        defaultEspacioFiltering("largo.greaterThan=" + SMALLER_LARGO, "largo.greaterThan=" + DEFAULT_LARGO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho equals to
        defaultEspacioFiltering("ancho.equals=" + DEFAULT_ANCHO, "ancho.equals=" + UPDATED_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho in
        defaultEspacioFiltering("ancho.in=" + DEFAULT_ANCHO + "," + UPDATED_ANCHO, "ancho.in=" + UPDATED_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho is not null
        defaultEspacioFiltering("ancho.specified=true", "ancho.specified=false");
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho is greater than or equal to
        defaultEspacioFiltering("ancho.greaterThanOrEqual=" + DEFAULT_ANCHO, "ancho.greaterThanOrEqual=" + UPDATED_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho is less than or equal to
        defaultEspacioFiltering("ancho.lessThanOrEqual=" + DEFAULT_ANCHO, "ancho.lessThanOrEqual=" + SMALLER_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho is less than
        defaultEspacioFiltering("ancho.lessThan=" + UPDATED_ANCHO, "ancho.lessThan=" + DEFAULT_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAnchoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where ancho is greater than
        defaultEspacioFiltering("ancho.greaterThan=" + SMALLER_ANCHO, "ancho.greaterThan=" + DEFAULT_ANCHO);
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima equals to
        defaultEspacioFiltering("alturaMaxima.equals=" + DEFAULT_ALTURA_MAXIMA, "alturaMaxima.equals=" + UPDATED_ALTURA_MAXIMA);
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima in
        defaultEspacioFiltering(
            "alturaMaxima.in=" + DEFAULT_ALTURA_MAXIMA + "," + UPDATED_ALTURA_MAXIMA,
            "alturaMaxima.in=" + UPDATED_ALTURA_MAXIMA
        );
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima is not null
        defaultEspacioFiltering("alturaMaxima.specified=true", "alturaMaxima.specified=false");
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima is greater than or equal to
        defaultEspacioFiltering(
            "alturaMaxima.greaterThanOrEqual=" + DEFAULT_ALTURA_MAXIMA,
            "alturaMaxima.greaterThanOrEqual=" + UPDATED_ALTURA_MAXIMA
        );
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima is less than or equal to
        defaultEspacioFiltering(
            "alturaMaxima.lessThanOrEqual=" + DEFAULT_ALTURA_MAXIMA,
            "alturaMaxima.lessThanOrEqual=" + SMALLER_ALTURA_MAXIMA
        );
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima is less than
        defaultEspacioFiltering("alturaMaxima.lessThan=" + UPDATED_ALTURA_MAXIMA, "alturaMaxima.lessThan=" + DEFAULT_ALTURA_MAXIMA);
    }

    @Test
    @Transactional
    void getAllEspaciosByAlturaMaximaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where alturaMaxima is greater than
        defaultEspacioFiltering("alturaMaxima.greaterThan=" + SMALLER_ALTURA_MAXIMA, "alturaMaxima.greaterThan=" + DEFAULT_ALTURA_MAXIMA);
    }

    @Test
    @Transactional
    void getAllEspaciosByTipoVehiculoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where tipoVehiculo equals to
        defaultEspacioFiltering("tipoVehiculo.equals=" + DEFAULT_TIPO_VEHICULO, "tipoVehiculo.equals=" + UPDATED_TIPO_VEHICULO);
    }

    @Test
    @Transactional
    void getAllEspaciosByTipoVehiculoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where tipoVehiculo in
        defaultEspacioFiltering(
            "tipoVehiculo.in=" + DEFAULT_TIPO_VEHICULO + "," + UPDATED_TIPO_VEHICULO,
            "tipoVehiculo.in=" + UPDATED_TIPO_VEHICULO
        );
    }

    @Test
    @Transactional
    void getAllEspaciosByTipoVehiculoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        // Get all the espacioList where tipoVehiculo is not null
        defaultEspacioFiltering("tipoVehiculo.specified=true", "tipoVehiculo.specified=false");
    }

    @Test
    @Transactional
    void getAllEspaciosBySitioIsEqualToSomething() throws Exception {
        Sitio sitio;
        if (TestUtil.findAll(em, Sitio.class).isEmpty()) {
            espacioRepository.saveAndFlush(espacio);
            sitio = SitioResourceIT.createEntity();
        } else {
            sitio = TestUtil.findAll(em, Sitio.class).getFirst();
        }
        em.persist(sitio);
        em.flush();
        espacio.setSitio(sitio);
        espacioRepository.saveAndFlush(espacio);
        Long sitioId = sitio.getId();
        // Get all the espacioList where sitio equals to sitioId
        defaultEspacioShouldBeFound("sitioId.equals=" + sitioId);

        // Get all the espacioList where sitio equals to (sitioId + 1)
        defaultEspacioShouldNotBeFound("sitioId.equals=" + (sitioId + 1));
    }

    private void defaultEspacioFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEspacioShouldBeFound(shouldBeFound);
        defaultEspacioShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEspacioShouldBeFound(String filter) throws Exception {
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(espacio.getId().intValue())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO)))
            .andExpect(jsonPath("$.[*].largo").value(hasItem(sameNumber(DEFAULT_LARGO))))
            .andExpect(jsonPath("$.[*].ancho").value(hasItem(sameNumber(DEFAULT_ANCHO))))
            .andExpect(jsonPath("$.[*].alturaMaxima").value(hasItem(sameNumber(DEFAULT_ALTURA_MAXIMA))))
            .andExpect(jsonPath("$.[*].tipoVehiculo").value(hasItem(DEFAULT_TIPO_VEHICULO.toString())));

        // Check, that the count call also returns 1
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEspacioShouldNotBeFound(String filter) throws Exception {
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEspacioMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEspacio() throws Exception {
        // Get the espacio
        restEspacioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEspacio() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the espacio
        Espacio updatedEspacio = espacioRepository.findById(espacio.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEspacio are not directly saved in db
        em.detach(updatedEspacio);
        updatedEspacio
            .numero(UPDATED_NUMERO)
            .largo(UPDATED_LARGO)
            .ancho(UPDATED_ANCHO)
            .alturaMaxima(UPDATED_ALTURA_MAXIMA)
            .tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restEspacioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedEspacio.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedEspacio))
            )
            .andExpect(status().isOk());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEspacioToMatchAllProperties(updatedEspacio);
    }

    @Test
    @Transactional
    void putNonExistingEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(put(ENTITY_API_URL_ID, espacio.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isBadRequest());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(espacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEspacioWithPatch() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the espacio using partial update
        Espacio partialUpdatedEspacio = new Espacio();
        partialUpdatedEspacio.setId(espacio.getId());

        partialUpdatedEspacio.ancho(UPDATED_ANCHO).tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEspacio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEspacio))
            )
            .andExpect(status().isOk());

        // Validate the Espacio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEspacioUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedEspacio, espacio), getPersistedEspacio(espacio));
    }

    @Test
    @Transactional
    void fullUpdateEspacioWithPatch() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the espacio using partial update
        Espacio partialUpdatedEspacio = new Espacio();
        partialUpdatedEspacio.setId(espacio.getId());

        partialUpdatedEspacio
            .numero(UPDATED_NUMERO)
            .largo(UPDATED_LARGO)
            .ancho(UPDATED_ANCHO)
            .alturaMaxima(UPDATED_ALTURA_MAXIMA)
            .tipoVehiculo(UPDATED_TIPO_VEHICULO);

        restEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEspacio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEspacio))
            )
            .andExpect(status().isOk());

        // Validate the Espacio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEspacioUpdatableFieldsEquals(partialUpdatedEspacio, getPersistedEspacio(partialUpdatedEspacio));
    }

    @Test
    @Transactional
    void patchNonExistingEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, espacio.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(espacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(espacio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEspacio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        espacio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEspacioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(espacio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Espacio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEspacio() throws Exception {
        // Initialize the database
        insertedEspacio = espacioRepository.saveAndFlush(espacio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the espacio
        restEspacioMockMvc
            .perform(delete(ENTITY_API_URL_ID, espacio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return espacioRepository.count();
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

    protected Espacio getPersistedEspacio(Espacio espacio) {
        return espacioRepository.findById(espacio.getId()).orElseThrow();
    }

    protected void assertPersistedEspacioToMatchAllProperties(Espacio expectedEspacio) {
        assertEspacioAllPropertiesEquals(expectedEspacio, getPersistedEspacio(expectedEspacio));
    }

    protected void assertPersistedEspacioToMatchUpdatableProperties(Espacio expectedEspacio) {
        assertEspacioAllUpdatablePropertiesEquals(expectedEspacio, getPersistedEspacio(expectedEspacio));
    }
}
