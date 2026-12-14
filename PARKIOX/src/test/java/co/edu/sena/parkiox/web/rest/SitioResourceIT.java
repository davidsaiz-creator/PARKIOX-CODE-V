package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.SitioAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.SitioRepository;
import jakarta.persistence.EntityManager;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link SitioResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SitioResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_DIRECCION = "AAAAAAAAAA";
    private static final String UPDATED_DIRECCION = "BBBBBBBBBB";

    private static final String DEFAULT_TELEFONO = "AAAAAAAAAA";
    private static final String UPDATED_TELEFONO = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_HORARIO_APERTURA = LocalTime.NOON;
    private static final LocalTime UPDATED_HORARIO_APERTURA = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_HORARIO_CIERRE = LocalTime.NOON;
    private static final LocalTime UPDATED_HORARIO_CIERRE = LocalTime.MAX.withNano(0);

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final String DEFAULT_URL_CERTIFICADO_CTL = "AAAAAAAAAA";
    private static final String UPDATED_URL_CERTIFICADO_CTL = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/sitios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SitioRepository sitioRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSitioMockMvc;

    private Sitio sitio;

    private Sitio insertedSitio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Sitio createEntity() {
        return new Sitio()
            .nombre(DEFAULT_NOMBRE)
            .direccion(DEFAULT_DIRECCION)
            .telefono(DEFAULT_TELEFONO)
            .horarioApertura(DEFAULT_HORARIO_APERTURA)
            .horarioCierre(DEFAULT_HORARIO_CIERRE)
            .descripcion(DEFAULT_DESCRIPCION)
            .urlCertificadoCtl(DEFAULT_URL_CERTIFICADO_CTL);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Sitio createUpdatedEntity() {
        return new Sitio()
            .nombre(UPDATED_NOMBRE)
            .direccion(UPDATED_DIRECCION)
            .telefono(UPDATED_TELEFONO)
            .horarioApertura(UPDATED_HORARIO_APERTURA)
            .horarioCierre(UPDATED_HORARIO_CIERRE)
            .descripcion(UPDATED_DESCRIPCION)
            .urlCertificadoCtl(UPDATED_URL_CERTIFICADO_CTL);
    }

    @BeforeEach
    void initTest() {
        sitio = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSitio != null) {
            sitioRepository.delete(insertedSitio);
            insertedSitio = null;
        }
    }

    @Test
    @Transactional
    void createSitio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Sitio
        var returnedSitio = om.readValue(
            restSitioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Sitio.class
        );

        // Validate the Sitio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertSitioUpdatableFieldsEquals(returnedSitio, getPersistedSitio(returnedSitio));

        insertedSitio = returnedSitio;
    }

    @Test
    @Transactional
    void createSitioWithExistingId() throws Exception {
        // Create the Sitio with an existing ID
        sitio.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setNombre(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDireccionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setDireccion(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTelefonoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setTelefono(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHorarioAperturaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setHorarioApertura(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHorarioCierreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setHorarioCierre(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUrlCertificadoCtlIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        sitio.setUrlCertificadoCtl(null);

        // Create the Sitio, which fails.

        restSitioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSitios() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList
        restSitioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(sitio.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].direccion").value(hasItem(DEFAULT_DIRECCION)))
            .andExpect(jsonPath("$.[*].telefono").value(hasItem(DEFAULT_TELEFONO)))
            .andExpect(jsonPath("$.[*].horarioApertura").value(hasItem(DEFAULT_HORARIO_APERTURA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].horarioCierre").value(hasItem(DEFAULT_HORARIO_CIERRE.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].urlCertificadoCtl").value(hasItem(DEFAULT_URL_CERTIFICADO_CTL)));
    }

    @Test
    @Transactional
    void getSitio() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get the sitio
        restSitioMockMvc
            .perform(get(ENTITY_API_URL_ID, sitio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(sitio.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.direccion").value(DEFAULT_DIRECCION))
            .andExpect(jsonPath("$.telefono").value(DEFAULT_TELEFONO))
            .andExpect(jsonPath("$.horarioApertura").value(DEFAULT_HORARIO_APERTURA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.horarioCierre").value(DEFAULT_HORARIO_CIERRE.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.urlCertificadoCtl").value(DEFAULT_URL_CERTIFICADO_CTL));
    }

    @Test
    @Transactional
    void getSitiosByIdFiltering() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        Long id = sitio.getId();

        defaultSitioFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSitioFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSitioFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSitiosByNombreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where nombre equals to
        defaultSitioFiltering("nombre.equals=" + DEFAULT_NOMBRE, "nombre.equals=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllSitiosByNombreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where nombre in
        defaultSitioFiltering("nombre.in=" + DEFAULT_NOMBRE + "," + UPDATED_NOMBRE, "nombre.in=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllSitiosByNombreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where nombre is not null
        defaultSitioFiltering("nombre.specified=true", "nombre.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByNombreContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where nombre contains
        defaultSitioFiltering("nombre.contains=" + DEFAULT_NOMBRE, "nombre.contains=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllSitiosByNombreNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where nombre does not contain
        defaultSitioFiltering("nombre.doesNotContain=" + UPDATED_NOMBRE, "nombre.doesNotContain=" + DEFAULT_NOMBRE);
    }

    @Test
    @Transactional
    void getAllSitiosByDireccionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where direccion equals to
        defaultSitioFiltering("direccion.equals=" + DEFAULT_DIRECCION, "direccion.equals=" + UPDATED_DIRECCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDireccionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where direccion in
        defaultSitioFiltering("direccion.in=" + DEFAULT_DIRECCION + "," + UPDATED_DIRECCION, "direccion.in=" + UPDATED_DIRECCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDireccionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where direccion is not null
        defaultSitioFiltering("direccion.specified=true", "direccion.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByDireccionContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where direccion contains
        defaultSitioFiltering("direccion.contains=" + DEFAULT_DIRECCION, "direccion.contains=" + UPDATED_DIRECCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDireccionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where direccion does not contain
        defaultSitioFiltering("direccion.doesNotContain=" + UPDATED_DIRECCION, "direccion.doesNotContain=" + DEFAULT_DIRECCION);
    }

    @Test
    @Transactional
    void getAllSitiosByTelefonoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where telefono equals to
        defaultSitioFiltering("telefono.equals=" + DEFAULT_TELEFONO, "telefono.equals=" + UPDATED_TELEFONO);
    }

    @Test
    @Transactional
    void getAllSitiosByTelefonoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where telefono in
        defaultSitioFiltering("telefono.in=" + DEFAULT_TELEFONO + "," + UPDATED_TELEFONO, "telefono.in=" + UPDATED_TELEFONO);
    }

    @Test
    @Transactional
    void getAllSitiosByTelefonoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where telefono is not null
        defaultSitioFiltering("telefono.specified=true", "telefono.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByTelefonoContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where telefono contains
        defaultSitioFiltering("telefono.contains=" + DEFAULT_TELEFONO, "telefono.contains=" + UPDATED_TELEFONO);
    }

    @Test
    @Transactional
    void getAllSitiosByTelefonoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where telefono does not contain
        defaultSitioFiltering("telefono.doesNotContain=" + UPDATED_TELEFONO, "telefono.doesNotContain=" + DEFAULT_TELEFONO);
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioAperturaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioApertura equals to
        defaultSitioFiltering("horarioApertura.equals=" + DEFAULT_HORARIO_APERTURA, "horarioApertura.equals=" + UPDATED_HORARIO_APERTURA);
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioAperturaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioApertura in
        defaultSitioFiltering(
            "horarioApertura.in=" + DEFAULT_HORARIO_APERTURA + "," + UPDATED_HORARIO_APERTURA,
            "horarioApertura.in=" + UPDATED_HORARIO_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioAperturaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioApertura is not null
        defaultSitioFiltering("horarioApertura.specified=true", "horarioApertura.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioCierreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioCierre equals to
        defaultSitioFiltering("horarioCierre.equals=" + DEFAULT_HORARIO_CIERRE, "horarioCierre.equals=" + UPDATED_HORARIO_CIERRE);
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioCierreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioCierre in
        defaultSitioFiltering(
            "horarioCierre.in=" + DEFAULT_HORARIO_CIERRE + "," + UPDATED_HORARIO_CIERRE,
            "horarioCierre.in=" + UPDATED_HORARIO_CIERRE
        );
    }

    @Test
    @Transactional
    void getAllSitiosByHorarioCierreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where horarioCierre is not null
        defaultSitioFiltering("horarioCierre.specified=true", "horarioCierre.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByDescripcionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where descripcion equals to
        defaultSitioFiltering("descripcion.equals=" + DEFAULT_DESCRIPCION, "descripcion.equals=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDescripcionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where descripcion in
        defaultSitioFiltering("descripcion.in=" + DEFAULT_DESCRIPCION + "," + UPDATED_DESCRIPCION, "descripcion.in=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDescripcionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where descripcion is not null
        defaultSitioFiltering("descripcion.specified=true", "descripcion.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByDescripcionContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where descripcion contains
        defaultSitioFiltering("descripcion.contains=" + DEFAULT_DESCRIPCION, "descripcion.contains=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllSitiosByDescripcionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where descripcion does not contain
        defaultSitioFiltering("descripcion.doesNotContain=" + UPDATED_DESCRIPCION, "descripcion.doesNotContain=" + DEFAULT_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllSitiosByUrlCertificadoCtlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where urlCertificadoCtl equals to
        defaultSitioFiltering(
            "urlCertificadoCtl.equals=" + DEFAULT_URL_CERTIFICADO_CTL,
            "urlCertificadoCtl.equals=" + UPDATED_URL_CERTIFICADO_CTL
        );
    }

    @Test
    @Transactional
    void getAllSitiosByUrlCertificadoCtlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where urlCertificadoCtl in
        defaultSitioFiltering(
            "urlCertificadoCtl.in=" + DEFAULT_URL_CERTIFICADO_CTL + "," + UPDATED_URL_CERTIFICADO_CTL,
            "urlCertificadoCtl.in=" + UPDATED_URL_CERTIFICADO_CTL
        );
    }

    @Test
    @Transactional
    void getAllSitiosByUrlCertificadoCtlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where urlCertificadoCtl is not null
        defaultSitioFiltering("urlCertificadoCtl.specified=true", "urlCertificadoCtl.specified=false");
    }

    @Test
    @Transactional
    void getAllSitiosByUrlCertificadoCtlContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where urlCertificadoCtl contains
        defaultSitioFiltering(
            "urlCertificadoCtl.contains=" + DEFAULT_URL_CERTIFICADO_CTL,
            "urlCertificadoCtl.contains=" + UPDATED_URL_CERTIFICADO_CTL
        );
    }

    @Test
    @Transactional
    void getAllSitiosByUrlCertificadoCtlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        // Get all the sitioList where urlCertificadoCtl does not contain
        defaultSitioFiltering(
            "urlCertificadoCtl.doesNotContain=" + UPDATED_URL_CERTIFICADO_CTL,
            "urlCertificadoCtl.doesNotContain=" + DEFAULT_URL_CERTIFICADO_CTL
        );
    }

    private void defaultSitioFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSitioShouldBeFound(shouldBeFound);
        defaultSitioShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSitioShouldBeFound(String filter) throws Exception {
        restSitioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(sitio.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].direccion").value(hasItem(DEFAULT_DIRECCION)))
            .andExpect(jsonPath("$.[*].telefono").value(hasItem(DEFAULT_TELEFONO)))
            .andExpect(jsonPath("$.[*].horarioApertura").value(hasItem(DEFAULT_HORARIO_APERTURA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].horarioCierre").value(hasItem(DEFAULT_HORARIO_CIERRE.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].urlCertificadoCtl").value(hasItem(DEFAULT_URL_CERTIFICADO_CTL)));

        // Check, that the count call also returns 1
        restSitioMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSitioShouldNotBeFound(String filter) throws Exception {
        restSitioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSitioMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSitio() throws Exception {
        // Get the sitio
        restSitioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSitio() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the sitio
        Sitio updatedSitio = sitioRepository.findById(sitio.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSitio are not directly saved in db
        em.detach(updatedSitio);
        updatedSitio
            .nombre(UPDATED_NOMBRE)
            .direccion(UPDATED_DIRECCION)
            .telefono(UPDATED_TELEFONO)
            .horarioApertura(UPDATED_HORARIO_APERTURA)
            .horarioCierre(UPDATED_HORARIO_CIERRE)
            .descripcion(UPDATED_DESCRIPCION)
            .urlCertificadoCtl(UPDATED_URL_CERTIFICADO_CTL);

        restSitioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedSitio.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedSitio))
            )
            .andExpect(status().isOk());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSitioToMatchAllProperties(updatedSitio);
    }

    @Test
    @Transactional
    void putNonExistingSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(put(ENTITY_API_URL_ID, sitio.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isBadRequest());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(sitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSitioWithPatch() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the sitio using partial update
        Sitio partialUpdatedSitio = new Sitio();
        partialUpdatedSitio.setId(sitio.getId());

        partialUpdatedSitio
            .nombre(UPDATED_NOMBRE)
            .horarioApertura(UPDATED_HORARIO_APERTURA)
            .descripcion(UPDATED_DESCRIPCION)
            .urlCertificadoCtl(UPDATED_URL_CERTIFICADO_CTL);

        restSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSitio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSitio))
            )
            .andExpect(status().isOk());

        // Validate the Sitio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSitioUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedSitio, sitio), getPersistedSitio(sitio));
    }

    @Test
    @Transactional
    void fullUpdateSitioWithPatch() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the sitio using partial update
        Sitio partialUpdatedSitio = new Sitio();
        partialUpdatedSitio.setId(sitio.getId());

        partialUpdatedSitio
            .nombre(UPDATED_NOMBRE)
            .direccion(UPDATED_DIRECCION)
            .telefono(UPDATED_TELEFONO)
            .horarioApertura(UPDATED_HORARIO_APERTURA)
            .horarioCierre(UPDATED_HORARIO_CIERRE)
            .descripcion(UPDATED_DESCRIPCION)
            .urlCertificadoCtl(UPDATED_URL_CERTIFICADO_CTL);

        restSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSitio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSitio))
            )
            .andExpect(status().isOk());

        // Validate the Sitio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSitioUpdatableFieldsEquals(partialUpdatedSitio, getPersistedSitio(partialUpdatedSitio));
    }

    @Test
    @Transactional
    void patchNonExistingSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, sitio.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(sitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(sitio))
            )
            .andExpect(status().isBadRequest());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSitio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        sitio.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSitioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(sitio)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Sitio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSitio() throws Exception {
        // Initialize the database
        insertedSitio = sitioRepository.saveAndFlush(sitio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the sitio
        restSitioMockMvc
            .perform(delete(ENTITY_API_URL_ID, sitio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return sitioRepository.count();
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

    protected Sitio getPersistedSitio(Sitio sitio) {
        return sitioRepository.findById(sitio.getId()).orElseThrow();
    }

    protected void assertPersistedSitioToMatchAllProperties(Sitio expectedSitio) {
        assertSitioAllPropertiesEquals(expectedSitio, getPersistedSitio(expectedSitio));
    }

    protected void assertPersistedSitioToMatchUpdatableProperties(Sitio expectedSitio) {
        assertSitioAllUpdatablePropertiesEquals(expectedSitio, getPersistedSitio(expectedSitio));
    }
}
