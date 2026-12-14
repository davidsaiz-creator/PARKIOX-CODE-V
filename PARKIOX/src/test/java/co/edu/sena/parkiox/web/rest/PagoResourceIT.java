package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.PagoAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.parkiox.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Pago;
import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.domain.enumeration.EstadoPago;
import co.edu.sena.parkiox.domain.enumeration.MetodoPago;
import co.edu.sena.parkiox.repository.PagoRepository;
import co.edu.sena.parkiox.service.PagoService;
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
 * Integration tests for the {@link PagoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PagoResourceIT {

    private static final BigDecimal DEFAULT_MONTO = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTO = new BigDecimal(2);
    private static final BigDecimal SMALLER_MONTO = new BigDecimal(1 - 1);

    private static final MetodoPago DEFAULT_METODO_PAGO = MetodoPago.NEQUI;
    private static final MetodoPago UPDATED_METODO_PAGO = MetodoPago.PSE;

    private static final EstadoPago DEFAULT_ESTADO_PAGO = EstadoPago.PENDIENTE;
    private static final EstadoPago UPDATED_ESTADO_PAGO = EstadoPago.APROBADO;

    private static final String DEFAULT_REFERENCIA_EXTERNA = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCIA_EXTERNA = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_DE_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_DE_CREACION = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_PROCESADO_EN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PROCESADO_EN = Instant.ofEpochMilli(1701813022529L);

    private static final String DEFAULT_COMPROBANTE_URL = "AAAAAAAAAA";
    private static final String UPDATED_COMPROBANTE_URL = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/pagos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PagoRepository pagoRepository;

    @Mock
    private PagoRepository pagoRepositoryMock;

    @Mock
    private PagoService pagoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPagoMockMvc;

    private Pago pago;

    private Pago insertedPago;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Pago createEntity(EntityManager em) {
        Pago pago = new Pago()
            .monto(DEFAULT_MONTO)
            .metodoPago(DEFAULT_METODO_PAGO)
            .estadoPago(DEFAULT_ESTADO_PAGO)
            .referenciaExterna(DEFAULT_REFERENCIA_EXTERNA)
            .fechaDeCreacion(DEFAULT_FECHA_DE_CREACION)
            .procesadoEn(DEFAULT_PROCESADO_EN)
            .comprobanteUrl(DEFAULT_COMPROBANTE_URL);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        pago.setReserva(reserva);
        return pago;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Pago createUpdatedEntity(EntityManager em) {
        Pago updatedPago = new Pago()
            .monto(UPDATED_MONTO)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .referenciaExterna(UPDATED_REFERENCIA_EXTERNA)
            .fechaDeCreacion(UPDATED_FECHA_DE_CREACION)
            .procesadoEn(UPDATED_PROCESADO_EN)
            .comprobanteUrl(UPDATED_COMPROBANTE_URL);
        // Add required entity
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            reserva = ReservaResourceIT.createUpdatedEntity(em);
            em.persist(reserva);
            em.flush();
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        updatedPago.setReserva(reserva);
        return updatedPago;
    }

    @BeforeEach
    void initTest() {
        pago = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedPago != null) {
            pagoRepository.delete(insertedPago);
            insertedPago = null;
        }
    }

    @Test
    @Transactional
    void createPago() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Pago
        var returnedPago = om.readValue(
            restPagoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Pago.class
        );

        // Validate the Pago in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertPagoUpdatableFieldsEquals(returnedPago, getPersistedPago(returnedPago));

        insertedPago = returnedPago;
    }

    @Test
    @Transactional
    void createPagoWithExistingId() throws Exception {
        // Create the Pago with an existing ID
        pago.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMontoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setMonto(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMetodoPagoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setMetodoPago(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoPagoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setEstadoPago(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReferenciaExternaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setReferenciaExterna(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaDeCreacionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setFechaDeCreacion(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProcesadoEnIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pago.setProcesadoEn(null);

        // Create the Pago, which fails.

        restPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPagos() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList
        restPagoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pago.getId().intValue())))
            .andExpect(jsonPath("$.[*].monto").value(hasItem(sameNumber(DEFAULT_MONTO))))
            .andExpect(jsonPath("$.[*].metodoPago").value(hasItem(DEFAULT_METODO_PAGO.toString())))
            .andExpect(jsonPath("$.[*].estadoPago").value(hasItem(DEFAULT_ESTADO_PAGO.toString())))
            .andExpect(jsonPath("$.[*].referenciaExterna").value(hasItem(DEFAULT_REFERENCIA_EXTERNA)))
            .andExpect(jsonPath("$.[*].fechaDeCreacion").value(hasItem(DEFAULT_FECHA_DE_CREACION.toString())))
            .andExpect(jsonPath("$.[*].procesadoEn").value(hasItem(DEFAULT_PROCESADO_EN.toString())))
            .andExpect(jsonPath("$.[*].comprobanteUrl").value(hasItem(DEFAULT_COMPROBANTE_URL)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPagosWithEagerRelationshipsIsEnabled() throws Exception {
        when(pagoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPagoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(pagoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPagosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(pagoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPagoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(pagoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPago() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get the pago
        restPagoMockMvc
            .perform(get(ENTITY_API_URL_ID, pago.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(pago.getId().intValue()))
            .andExpect(jsonPath("$.monto").value(sameNumber(DEFAULT_MONTO)))
            .andExpect(jsonPath("$.metodoPago").value(DEFAULT_METODO_PAGO.toString()))
            .andExpect(jsonPath("$.estadoPago").value(DEFAULT_ESTADO_PAGO.toString()))
            .andExpect(jsonPath("$.referenciaExterna").value(DEFAULT_REFERENCIA_EXTERNA))
            .andExpect(jsonPath("$.fechaDeCreacion").value(DEFAULT_FECHA_DE_CREACION.toString()))
            .andExpect(jsonPath("$.procesadoEn").value(DEFAULT_PROCESADO_EN.toString()))
            .andExpect(jsonPath("$.comprobanteUrl").value(DEFAULT_COMPROBANTE_URL));
    }

    @Test
    @Transactional
    void getPagosByIdFiltering() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        Long id = pago.getId();

        defaultPagoFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPagoFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPagoFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto equals to
        defaultPagoFiltering("monto.equals=" + DEFAULT_MONTO, "monto.equals=" + UPDATED_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto in
        defaultPagoFiltering("monto.in=" + DEFAULT_MONTO + "," + UPDATED_MONTO, "monto.in=" + UPDATED_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto is not null
        defaultPagoFiltering("monto.specified=true", "monto.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto is greater than or equal to
        defaultPagoFiltering("monto.greaterThanOrEqual=" + DEFAULT_MONTO, "monto.greaterThanOrEqual=" + UPDATED_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto is less than or equal to
        defaultPagoFiltering("monto.lessThanOrEqual=" + DEFAULT_MONTO, "monto.lessThanOrEqual=" + SMALLER_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto is less than
        defaultPagoFiltering("monto.lessThan=" + UPDATED_MONTO, "monto.lessThan=" + DEFAULT_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMontoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where monto is greater than
        defaultPagoFiltering("monto.greaterThan=" + SMALLER_MONTO, "monto.greaterThan=" + DEFAULT_MONTO);
    }

    @Test
    @Transactional
    void getAllPagosByMetodoPagoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where metodoPago equals to
        defaultPagoFiltering("metodoPago.equals=" + DEFAULT_METODO_PAGO, "metodoPago.equals=" + UPDATED_METODO_PAGO);
    }

    @Test
    @Transactional
    void getAllPagosByMetodoPagoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where metodoPago in
        defaultPagoFiltering("metodoPago.in=" + DEFAULT_METODO_PAGO + "," + UPDATED_METODO_PAGO, "metodoPago.in=" + UPDATED_METODO_PAGO);
    }

    @Test
    @Transactional
    void getAllPagosByMetodoPagoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where metodoPago is not null
        defaultPagoFiltering("metodoPago.specified=true", "metodoPago.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByEstadoPagoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where estadoPago equals to
        defaultPagoFiltering("estadoPago.equals=" + DEFAULT_ESTADO_PAGO, "estadoPago.equals=" + UPDATED_ESTADO_PAGO);
    }

    @Test
    @Transactional
    void getAllPagosByEstadoPagoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where estadoPago in
        defaultPagoFiltering("estadoPago.in=" + DEFAULT_ESTADO_PAGO + "," + UPDATED_ESTADO_PAGO, "estadoPago.in=" + UPDATED_ESTADO_PAGO);
    }

    @Test
    @Transactional
    void getAllPagosByEstadoPagoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where estadoPago is not null
        defaultPagoFiltering("estadoPago.specified=true", "estadoPago.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByReferenciaExternaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where referenciaExterna equals to
        defaultPagoFiltering(
            "referenciaExterna.equals=" + DEFAULT_REFERENCIA_EXTERNA,
            "referenciaExterna.equals=" + UPDATED_REFERENCIA_EXTERNA
        );
    }

    @Test
    @Transactional
    void getAllPagosByReferenciaExternaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where referenciaExterna in
        defaultPagoFiltering(
            "referenciaExterna.in=" + DEFAULT_REFERENCIA_EXTERNA + "," + UPDATED_REFERENCIA_EXTERNA,
            "referenciaExterna.in=" + UPDATED_REFERENCIA_EXTERNA
        );
    }

    @Test
    @Transactional
    void getAllPagosByReferenciaExternaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where referenciaExterna is not null
        defaultPagoFiltering("referenciaExterna.specified=true", "referenciaExterna.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByReferenciaExternaContainsSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where referenciaExterna contains
        defaultPagoFiltering(
            "referenciaExterna.contains=" + DEFAULT_REFERENCIA_EXTERNA,
            "referenciaExterna.contains=" + UPDATED_REFERENCIA_EXTERNA
        );
    }

    @Test
    @Transactional
    void getAllPagosByReferenciaExternaNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where referenciaExterna does not contain
        defaultPagoFiltering(
            "referenciaExterna.doesNotContain=" + UPDATED_REFERENCIA_EXTERNA,
            "referenciaExterna.doesNotContain=" + DEFAULT_REFERENCIA_EXTERNA
        );
    }

    @Test
    @Transactional
    void getAllPagosByFechaDeCreacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where fechaDeCreacion equals to
        defaultPagoFiltering("fechaDeCreacion.equals=" + DEFAULT_FECHA_DE_CREACION, "fechaDeCreacion.equals=" + UPDATED_FECHA_DE_CREACION);
    }

    @Test
    @Transactional
    void getAllPagosByFechaDeCreacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where fechaDeCreacion in
        defaultPagoFiltering(
            "fechaDeCreacion.in=" + DEFAULT_FECHA_DE_CREACION + "," + UPDATED_FECHA_DE_CREACION,
            "fechaDeCreacion.in=" + UPDATED_FECHA_DE_CREACION
        );
    }

    @Test
    @Transactional
    void getAllPagosByFechaDeCreacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where fechaDeCreacion is not null
        defaultPagoFiltering("fechaDeCreacion.specified=true", "fechaDeCreacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByProcesadoEnIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where procesadoEn equals to
        defaultPagoFiltering("procesadoEn.equals=" + DEFAULT_PROCESADO_EN, "procesadoEn.equals=" + UPDATED_PROCESADO_EN);
    }

    @Test
    @Transactional
    void getAllPagosByProcesadoEnIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where procesadoEn in
        defaultPagoFiltering(
            "procesadoEn.in=" + DEFAULT_PROCESADO_EN + "," + UPDATED_PROCESADO_EN,
            "procesadoEn.in=" + UPDATED_PROCESADO_EN
        );
    }

    @Test
    @Transactional
    void getAllPagosByProcesadoEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where procesadoEn is not null
        defaultPagoFiltering("procesadoEn.specified=true", "procesadoEn.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByComprobanteUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where comprobanteUrl equals to
        defaultPagoFiltering("comprobanteUrl.equals=" + DEFAULT_COMPROBANTE_URL, "comprobanteUrl.equals=" + UPDATED_COMPROBANTE_URL);
    }

    @Test
    @Transactional
    void getAllPagosByComprobanteUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where comprobanteUrl in
        defaultPagoFiltering(
            "comprobanteUrl.in=" + DEFAULT_COMPROBANTE_URL + "," + UPDATED_COMPROBANTE_URL,
            "comprobanteUrl.in=" + UPDATED_COMPROBANTE_URL
        );
    }

    @Test
    @Transactional
    void getAllPagosByComprobanteUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where comprobanteUrl is not null
        defaultPagoFiltering("comprobanteUrl.specified=true", "comprobanteUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllPagosByComprobanteUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where comprobanteUrl contains
        defaultPagoFiltering("comprobanteUrl.contains=" + DEFAULT_COMPROBANTE_URL, "comprobanteUrl.contains=" + UPDATED_COMPROBANTE_URL);
    }

    @Test
    @Transactional
    void getAllPagosByComprobanteUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        // Get all the pagoList where comprobanteUrl does not contain
        defaultPagoFiltering(
            "comprobanteUrl.doesNotContain=" + UPDATED_COMPROBANTE_URL,
            "comprobanteUrl.doesNotContain=" + DEFAULT_COMPROBANTE_URL
        );
    }

    @Test
    @Transactional
    void getAllPagosByReservaIsEqualToSomething() throws Exception {
        Reserva reserva;
        if (TestUtil.findAll(em, Reserva.class).isEmpty()) {
            pagoRepository.saveAndFlush(pago);
            reserva = ReservaResourceIT.createEntity(em);
        } else {
            reserva = TestUtil.findAll(em, Reserva.class).getFirst();
        }
        em.persist(reserva);
        em.flush();
        pago.setReserva(reserva);
        pagoRepository.saveAndFlush(pago);
        Long reservaId = reserva.getId();
        // Get all the pagoList where reserva equals to reservaId
        defaultPagoShouldBeFound("reservaId.equals=" + reservaId);

        // Get all the pagoList where reserva equals to (reservaId + 1)
        defaultPagoShouldNotBeFound("reservaId.equals=" + (reservaId + 1));
    }

    private void defaultPagoFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPagoShouldBeFound(shouldBeFound);
        defaultPagoShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPagoShouldBeFound(String filter) throws Exception {
        restPagoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pago.getId().intValue())))
            .andExpect(jsonPath("$.[*].monto").value(hasItem(sameNumber(DEFAULT_MONTO))))
            .andExpect(jsonPath("$.[*].metodoPago").value(hasItem(DEFAULT_METODO_PAGO.toString())))
            .andExpect(jsonPath("$.[*].estadoPago").value(hasItem(DEFAULT_ESTADO_PAGO.toString())))
            .andExpect(jsonPath("$.[*].referenciaExterna").value(hasItem(DEFAULT_REFERENCIA_EXTERNA)))
            .andExpect(jsonPath("$.[*].fechaDeCreacion").value(hasItem(DEFAULT_FECHA_DE_CREACION.toString())))
            .andExpect(jsonPath("$.[*].procesadoEn").value(hasItem(DEFAULT_PROCESADO_EN.toString())))
            .andExpect(jsonPath("$.[*].comprobanteUrl").value(hasItem(DEFAULT_COMPROBANTE_URL)));

        // Check, that the count call also returns 1
        restPagoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPagoShouldNotBeFound(String filter) throws Exception {
        restPagoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPagoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPago() throws Exception {
        // Get the pago
        restPagoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPago() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pago
        Pago updatedPago = pagoRepository.findById(pago.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPago are not directly saved in db
        em.detach(updatedPago);
        updatedPago
            .monto(UPDATED_MONTO)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .referenciaExterna(UPDATED_REFERENCIA_EXTERNA)
            .fechaDeCreacion(UPDATED_FECHA_DE_CREACION)
            .procesadoEn(UPDATED_PROCESADO_EN)
            .comprobanteUrl(UPDATED_COMPROBANTE_URL);

        restPagoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedPago.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedPago))
            )
            .andExpect(status().isOk());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPagoToMatchAllProperties(updatedPago);
    }

    @Test
    @Transactional
    void putNonExistingPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(put(ENTITY_API_URL_ID, pago.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(pago))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pago)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePagoWithPatch() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pago using partial update
        Pago partialUpdatedPago = new Pago();
        partialUpdatedPago.setId(pago.getId());

        partialUpdatedPago
            .monto(UPDATED_MONTO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .referenciaExterna(UPDATED_REFERENCIA_EXTERNA)
            .fechaDeCreacion(UPDATED_FECHA_DE_CREACION)
            .procesadoEn(UPDATED_PROCESADO_EN)
            .comprobanteUrl(UPDATED_COMPROBANTE_URL);

        restPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPago.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPago))
            )
            .andExpect(status().isOk());

        // Validate the Pago in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPagoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPago, pago), getPersistedPago(pago));
    }

    @Test
    @Transactional
    void fullUpdatePagoWithPatch() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pago using partial update
        Pago partialUpdatedPago = new Pago();
        partialUpdatedPago.setId(pago.getId());

        partialUpdatedPago
            .monto(UPDATED_MONTO)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .referenciaExterna(UPDATED_REFERENCIA_EXTERNA)
            .fechaDeCreacion(UPDATED_FECHA_DE_CREACION)
            .procesadoEn(UPDATED_PROCESADO_EN)
            .comprobanteUrl(UPDATED_COMPROBANTE_URL);

        restPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPago.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPago))
            )
            .andExpect(status().isOk());

        // Validate the Pago in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPagoUpdatableFieldsEquals(partialUpdatedPago, getPersistedPago(partialUpdatedPago));
    }

    @Test
    @Transactional
    void patchNonExistingPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(patch(ENTITY_API_URL_ID, pago.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(pago)))
            .andExpect(status().isBadRequest());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(pago))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pago.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(pago)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Pago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePago() throws Exception {
        // Initialize the database
        insertedPago = pagoRepository.saveAndFlush(pago);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the pago
        restPagoMockMvc
            .perform(delete(ENTITY_API_URL_ID, pago.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return pagoRepository.count();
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

    protected Pago getPersistedPago(Pago pago) {
        return pagoRepository.findById(pago.getId()).orElseThrow();
    }

    protected void assertPersistedPagoToMatchAllProperties(Pago expectedPago) {
        assertPagoAllPropertiesEquals(expectedPago, getPersistedPago(expectedPago));
    }

    protected void assertPersistedPagoToMatchUpdatableProperties(Pago expectedPago) {
        assertPagoAllUpdatablePropertiesEquals(expectedPago, getPersistedPago(expectedPago));
    }
}
