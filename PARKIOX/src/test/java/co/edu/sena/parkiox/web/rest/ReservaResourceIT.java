package co.edu.sena.parkiox.web.rest;

import static co.edu.sena.parkiox.domain.ReservaAsserts.*;
import static co.edu.sena.parkiox.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.parkiox.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.parkiox.IntegrationTest;
import co.edu.sena.parkiox.domain.Cuenta;
import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.domain.Vehiculo;
import co.edu.sena.parkiox.domain.enumeration.EstadoReserva;
import co.edu.sena.parkiox.repository.ReservaRepository;
import co.edu.sena.parkiox.service.ReservaService;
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
 * Integration tests for the {@link ReservaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ReservaResourceIT {

    private static final String DEFAULT_CODIGO_RESERVA = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO_RESERVA = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_RESERVA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_RESERVA = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_FECHA_INICIO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_INICIO = Instant.ofEpochMilli(1701813022529L);

    private static final Instant DEFAULT_FECHA_FIN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_FIN = Instant.ofEpochMilli(1701813022529L);

    private static final BigDecimal DEFAULT_VALOR_TOTAL = new BigDecimal(1);
    private static final BigDecimal UPDATED_VALOR_TOTAL = new BigDecimal(2);
    private static final BigDecimal SMALLER_VALOR_TOTAL = new BigDecimal(1 - 1);

    private static final EstadoReserva DEFAULT_ESTADO = EstadoReserva.PENDIENTE;
    private static final EstadoReserva UPDATED_ESTADO = EstadoReserva.CONFIRMADA;

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CANCELACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CANCELACION = Instant.ofEpochMilli(1701813022529L);

    private static final String ENTITY_API_URL = "/api/reservas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ReservaRepository reservaRepository;

    @Mock
    private ReservaRepository reservaRepositoryMock;

    @Mock
    private ReservaService reservaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReservaMockMvc;

    private Reserva reserva;

    private Reserva insertedReserva;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Reserva createEntity(EntityManager em) {
        Reserva reserva = new Reserva()
            .codigoReserva(DEFAULT_CODIGO_RESERVA)
            .fechaReserva(DEFAULT_FECHA_RESERVA)
            .fechaInicio(DEFAULT_FECHA_INICIO)
            .fechaFin(DEFAULT_FECHA_FIN)
            .valorTotal(DEFAULT_VALOR_TOTAL)
            .estado(DEFAULT_ESTADO)
            .observaciones(DEFAULT_OBSERVACIONES)
            .fechaCancelacion(DEFAULT_FECHA_CANCELACION);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        reserva.setCuenta(cuenta);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        reserva.setVehiculo(vehiculo);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        reserva.setEspacio(espacio);
        return reserva;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Reserva createUpdatedEntity(EntityManager em) {
        Reserva updatedReserva = new Reserva()
            .codigoReserva(UPDATED_CODIGO_RESERVA)
            .fechaReserva(UPDATED_FECHA_RESERVA)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .valorTotal(UPDATED_VALOR_TOTAL)
            .estado(UPDATED_ESTADO)
            .observaciones(UPDATED_OBSERVACIONES)
            .fechaCancelacion(UPDATED_FECHA_CANCELACION);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createUpdatedEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        updatedReserva.setCuenta(cuenta);
        // Add required entity
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            vehiculo = VehiculoResourceIT.createUpdatedEntity();
            em.persist(vehiculo);
            em.flush();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        updatedReserva.setVehiculo(vehiculo);
        // Add required entity
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            espacio = EspacioResourceIT.createUpdatedEntity(em);
            em.persist(espacio);
            em.flush();
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        updatedReserva.setEspacio(espacio);
        return updatedReserva;
    }

    @BeforeEach
    void initTest() {
        reserva = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedReserva != null) {
            reservaRepository.delete(insertedReserva);
            insertedReserva = null;
        }
    }

    @Test
    @Transactional
    void createReserva() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Reserva
        var returnedReserva = om.readValue(
            restReservaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Reserva.class
        );

        // Validate the Reserva in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertReservaUpdatableFieldsEquals(returnedReserva, getPersistedReserva(returnedReserva));

        insertedReserva = returnedReserva;
    }

    @Test
    @Transactional
    void createReservaWithExistingId() throws Exception {
        // Create the Reserva with an existing ID
        reserva.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoReservaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setCodigoReserva(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaReservaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setFechaReserva(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setFechaInicio(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaFinIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setFechaFin(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkValorTotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setValorTotal(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reserva.setEstado(null);

        // Create the Reserva, which fails.

        restReservaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllReservas() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList
        restReservaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reserva.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigoReserva").value(hasItem(DEFAULT_CODIGO_RESERVA)))
            .andExpect(jsonPath("$.[*].fechaReserva").value(hasItem(DEFAULT_FECHA_RESERVA.toString())))
            .andExpect(jsonPath("$.[*].fechaInicio").value(hasItem(DEFAULT_FECHA_INICIO.toString())))
            .andExpect(jsonPath("$.[*].fechaFin").value(hasItem(DEFAULT_FECHA_FIN.toString())))
            .andExpect(jsonPath("$.[*].valorTotal").value(hasItem(sameNumber(DEFAULT_VALOR_TOTAL))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].fechaCancelacion").value(hasItem(DEFAULT_FECHA_CANCELACION.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReservasWithEagerRelationshipsIsEnabled() throws Exception {
        when(reservaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReservaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(reservaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReservasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(reservaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReservaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(reservaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getReserva() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get the reserva
        restReservaMockMvc
            .perform(get(ENTITY_API_URL_ID, reserva.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(reserva.getId().intValue()))
            .andExpect(jsonPath("$.codigoReserva").value(DEFAULT_CODIGO_RESERVA))
            .andExpect(jsonPath("$.fechaReserva").value(DEFAULT_FECHA_RESERVA.toString()))
            .andExpect(jsonPath("$.fechaInicio").value(DEFAULT_FECHA_INICIO.toString()))
            .andExpect(jsonPath("$.fechaFin").value(DEFAULT_FECHA_FIN.toString()))
            .andExpect(jsonPath("$.valorTotal").value(sameNumber(DEFAULT_VALOR_TOTAL)))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES))
            .andExpect(jsonPath("$.fechaCancelacion").value(DEFAULT_FECHA_CANCELACION.toString()));
    }

    @Test
    @Transactional
    void getReservasByIdFiltering() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        Long id = reserva.getId();

        defaultReservaFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultReservaFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultReservaFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReservasByCodigoReservaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where codigoReserva equals to
        defaultReservaFiltering("codigoReserva.equals=" + DEFAULT_CODIGO_RESERVA, "codigoReserva.equals=" + UPDATED_CODIGO_RESERVA);
    }

    @Test
    @Transactional
    void getAllReservasByCodigoReservaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where codigoReserva in
        defaultReservaFiltering(
            "codigoReserva.in=" + DEFAULT_CODIGO_RESERVA + "," + UPDATED_CODIGO_RESERVA,
            "codigoReserva.in=" + UPDATED_CODIGO_RESERVA
        );
    }

    @Test
    @Transactional
    void getAllReservasByCodigoReservaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where codigoReserva is not null
        defaultReservaFiltering("codigoReserva.specified=true", "codigoReserva.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByCodigoReservaContainsSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where codigoReserva contains
        defaultReservaFiltering("codigoReserva.contains=" + DEFAULT_CODIGO_RESERVA, "codigoReserva.contains=" + UPDATED_CODIGO_RESERVA);
    }

    @Test
    @Transactional
    void getAllReservasByCodigoReservaNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where codigoReserva does not contain
        defaultReservaFiltering(
            "codigoReserva.doesNotContain=" + UPDATED_CODIGO_RESERVA,
            "codigoReserva.doesNotContain=" + DEFAULT_CODIGO_RESERVA
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaReservaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaReserva equals to
        defaultReservaFiltering("fechaReserva.equals=" + DEFAULT_FECHA_RESERVA, "fechaReserva.equals=" + UPDATED_FECHA_RESERVA);
    }

    @Test
    @Transactional
    void getAllReservasByFechaReservaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaReserva in
        defaultReservaFiltering(
            "fechaReserva.in=" + DEFAULT_FECHA_RESERVA + "," + UPDATED_FECHA_RESERVA,
            "fechaReserva.in=" + UPDATED_FECHA_RESERVA
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaReservaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaReserva is not null
        defaultReservaFiltering("fechaReserva.specified=true", "fechaReserva.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByFechaInicioIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaInicio equals to
        defaultReservaFiltering("fechaInicio.equals=" + DEFAULT_FECHA_INICIO, "fechaInicio.equals=" + UPDATED_FECHA_INICIO);
    }

    @Test
    @Transactional
    void getAllReservasByFechaInicioIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaInicio in
        defaultReservaFiltering(
            "fechaInicio.in=" + DEFAULT_FECHA_INICIO + "," + UPDATED_FECHA_INICIO,
            "fechaInicio.in=" + UPDATED_FECHA_INICIO
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaInicioIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaInicio is not null
        defaultReservaFiltering("fechaInicio.specified=true", "fechaInicio.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByFechaFinIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaFin equals to
        defaultReservaFiltering("fechaFin.equals=" + DEFAULT_FECHA_FIN, "fechaFin.equals=" + UPDATED_FECHA_FIN);
    }

    @Test
    @Transactional
    void getAllReservasByFechaFinIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaFin in
        defaultReservaFiltering("fechaFin.in=" + DEFAULT_FECHA_FIN + "," + UPDATED_FECHA_FIN, "fechaFin.in=" + UPDATED_FECHA_FIN);
    }

    @Test
    @Transactional
    void getAllReservasByFechaFinIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaFin is not null
        defaultReservaFiltering("fechaFin.specified=true", "fechaFin.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal equals to
        defaultReservaFiltering("valorTotal.equals=" + DEFAULT_VALOR_TOTAL, "valorTotal.equals=" + UPDATED_VALOR_TOTAL);
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal in
        defaultReservaFiltering("valorTotal.in=" + DEFAULT_VALOR_TOTAL + "," + UPDATED_VALOR_TOTAL, "valorTotal.in=" + UPDATED_VALOR_TOTAL);
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal is not null
        defaultReservaFiltering("valorTotal.specified=true", "valorTotal.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal is greater than or equal to
        defaultReservaFiltering(
            "valorTotal.greaterThanOrEqual=" + DEFAULT_VALOR_TOTAL,
            "valorTotal.greaterThanOrEqual=" + UPDATED_VALOR_TOTAL
        );
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal is less than or equal to
        defaultReservaFiltering("valorTotal.lessThanOrEqual=" + DEFAULT_VALOR_TOTAL, "valorTotal.lessThanOrEqual=" + SMALLER_VALOR_TOTAL);
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal is less than
        defaultReservaFiltering("valorTotal.lessThan=" + UPDATED_VALOR_TOTAL, "valorTotal.lessThan=" + DEFAULT_VALOR_TOTAL);
    }

    @Test
    @Transactional
    void getAllReservasByValorTotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where valorTotal is greater than
        defaultReservaFiltering("valorTotal.greaterThan=" + SMALLER_VALOR_TOTAL, "valorTotal.greaterThan=" + DEFAULT_VALOR_TOTAL);
    }

    @Test
    @Transactional
    void getAllReservasByEstadoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where estado equals to
        defaultReservaFiltering("estado.equals=" + DEFAULT_ESTADO, "estado.equals=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllReservasByEstadoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where estado in
        defaultReservaFiltering("estado.in=" + DEFAULT_ESTADO + "," + UPDATED_ESTADO, "estado.in=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllReservasByEstadoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where estado is not null
        defaultReservaFiltering("estado.specified=true", "estado.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByObservacionesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where observaciones equals to
        defaultReservaFiltering("observaciones.equals=" + DEFAULT_OBSERVACIONES, "observaciones.equals=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllReservasByObservacionesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where observaciones in
        defaultReservaFiltering(
            "observaciones.in=" + DEFAULT_OBSERVACIONES + "," + UPDATED_OBSERVACIONES,
            "observaciones.in=" + UPDATED_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllReservasByObservacionesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where observaciones is not null
        defaultReservaFiltering("observaciones.specified=true", "observaciones.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByObservacionesContainsSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where observaciones contains
        defaultReservaFiltering("observaciones.contains=" + DEFAULT_OBSERVACIONES, "observaciones.contains=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllReservasByObservacionesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where observaciones does not contain
        defaultReservaFiltering(
            "observaciones.doesNotContain=" + UPDATED_OBSERVACIONES,
            "observaciones.doesNotContain=" + DEFAULT_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaCancelacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaCancelacion equals to
        defaultReservaFiltering(
            "fechaCancelacion.equals=" + DEFAULT_FECHA_CANCELACION,
            "fechaCancelacion.equals=" + UPDATED_FECHA_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaCancelacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaCancelacion in
        defaultReservaFiltering(
            "fechaCancelacion.in=" + DEFAULT_FECHA_CANCELACION + "," + UPDATED_FECHA_CANCELACION,
            "fechaCancelacion.in=" + UPDATED_FECHA_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllReservasByFechaCancelacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        // Get all the reservaList where fechaCancelacion is not null
        defaultReservaFiltering("fechaCancelacion.specified=true", "fechaCancelacion.specified=false");
    }

    @Test
    @Transactional
    void getAllReservasByCuentaIsEqualToSomething() throws Exception {
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            reservaRepository.saveAndFlush(reserva);
            cuenta = CuentaResourceIT.createEntity(em);
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        em.persist(cuenta);
        em.flush();
        reserva.setCuenta(cuenta);
        reservaRepository.saveAndFlush(reserva);
        Long cuentaId = cuenta.getId();
        // Get all the reservaList where cuenta equals to cuentaId
        defaultReservaShouldBeFound("cuentaId.equals=" + cuentaId);

        // Get all the reservaList where cuenta equals to (cuentaId + 1)
        defaultReservaShouldNotBeFound("cuentaId.equals=" + (cuentaId + 1));
    }

    @Test
    @Transactional
    void getAllReservasByVehiculoIsEqualToSomething() throws Exception {
        Vehiculo vehiculo;
        if (TestUtil.findAll(em, Vehiculo.class).isEmpty()) {
            reservaRepository.saveAndFlush(reserva);
            vehiculo = VehiculoResourceIT.createEntity();
        } else {
            vehiculo = TestUtil.findAll(em, Vehiculo.class).getFirst();
        }
        em.persist(vehiculo);
        em.flush();
        reserva.setVehiculo(vehiculo);
        reservaRepository.saveAndFlush(reserva);
        Long vehiculoId = vehiculo.getId();
        // Get all the reservaList where vehiculo equals to vehiculoId
        defaultReservaShouldBeFound("vehiculoId.equals=" + vehiculoId);

        // Get all the reservaList where vehiculo equals to (vehiculoId + 1)
        defaultReservaShouldNotBeFound("vehiculoId.equals=" + (vehiculoId + 1));
    }

    @Test
    @Transactional
    void getAllReservasByEspacioIsEqualToSomething() throws Exception {
        Espacio espacio;
        if (TestUtil.findAll(em, Espacio.class).isEmpty()) {
            reservaRepository.saveAndFlush(reserva);
            espacio = EspacioResourceIT.createEntity(em);
        } else {
            espacio = TestUtil.findAll(em, Espacio.class).getFirst();
        }
        em.persist(espacio);
        em.flush();
        reserva.setEspacio(espacio);
        reservaRepository.saveAndFlush(reserva);
        Long espacioId = espacio.getId();
        // Get all the reservaList where espacio equals to espacioId
        defaultReservaShouldBeFound("espacioId.equals=" + espacioId);

        // Get all the reservaList where espacio equals to (espacioId + 1)
        defaultReservaShouldNotBeFound("espacioId.equals=" + (espacioId + 1));
    }

    private void defaultReservaFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultReservaShouldBeFound(shouldBeFound);
        defaultReservaShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReservaShouldBeFound(String filter) throws Exception {
        restReservaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reserva.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigoReserva").value(hasItem(DEFAULT_CODIGO_RESERVA)))
            .andExpect(jsonPath("$.[*].fechaReserva").value(hasItem(DEFAULT_FECHA_RESERVA.toString())))
            .andExpect(jsonPath("$.[*].fechaInicio").value(hasItem(DEFAULT_FECHA_INICIO.toString())))
            .andExpect(jsonPath("$.[*].fechaFin").value(hasItem(DEFAULT_FECHA_FIN.toString())))
            .andExpect(jsonPath("$.[*].valorTotal").value(hasItem(sameNumber(DEFAULT_VALOR_TOTAL))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].fechaCancelacion").value(hasItem(DEFAULT_FECHA_CANCELACION.toString())));

        // Check, that the count call also returns 1
        restReservaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReservaShouldNotBeFound(String filter) throws Exception {
        restReservaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReservaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReserva() throws Exception {
        // Get the reserva
        restReservaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReserva() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reserva
        Reserva updatedReserva = reservaRepository.findById(reserva.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedReserva are not directly saved in db
        em.detach(updatedReserva);
        updatedReserva
            .codigoReserva(UPDATED_CODIGO_RESERVA)
            .fechaReserva(UPDATED_FECHA_RESERVA)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .valorTotal(UPDATED_VALOR_TOTAL)
            .estado(UPDATED_ESTADO)
            .observaciones(UPDATED_OBSERVACIONES)
            .fechaCancelacion(UPDATED_FECHA_CANCELACION);

        restReservaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedReserva.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedReserva))
            )
            .andExpect(status().isOk());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedReservaToMatchAllProperties(updatedReserva);
    }

    @Test
    @Transactional
    void putNonExistingReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(put(ENTITY_API_URL_ID, reserva.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isBadRequest());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reserva))
            )
            .andExpect(status().isBadRequest());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReservaWithPatch() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reserva using partial update
        Reserva partialUpdatedReserva = new Reserva();
        partialUpdatedReserva.setId(reserva.getId());

        partialUpdatedReserva
            .codigoReserva(UPDATED_CODIGO_RESERVA)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .valorTotal(UPDATED_VALOR_TOTAL)
            .estado(UPDATED_ESTADO);

        restReservaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReserva.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReserva))
            )
            .andExpect(status().isOk());

        // Validate the Reserva in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReservaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedReserva, reserva), getPersistedReserva(reserva));
    }

    @Test
    @Transactional
    void fullUpdateReservaWithPatch() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reserva using partial update
        Reserva partialUpdatedReserva = new Reserva();
        partialUpdatedReserva.setId(reserva.getId());

        partialUpdatedReserva
            .codigoReserva(UPDATED_CODIGO_RESERVA)
            .fechaReserva(UPDATED_FECHA_RESERVA)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .valorTotal(UPDATED_VALOR_TOTAL)
            .estado(UPDATED_ESTADO)
            .observaciones(UPDATED_OBSERVACIONES)
            .fechaCancelacion(UPDATED_FECHA_CANCELACION);

        restReservaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReserva.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReserva))
            )
            .andExpect(status().isOk());

        // Validate the Reserva in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReservaUpdatableFieldsEquals(partialUpdatedReserva, getPersistedReserva(partialUpdatedReserva));
    }

    @Test
    @Transactional
    void patchNonExistingReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, reserva.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reserva))
            )
            .andExpect(status().isBadRequest());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reserva))
            )
            .andExpect(status().isBadRequest());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReserva() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reserva.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReservaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reserva)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Reserva in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReserva() throws Exception {
        // Initialize the database
        insertedReserva = reservaRepository.saveAndFlush(reserva);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the reserva
        restReservaMockMvc
            .perform(delete(ENTITY_API_URL_ID, reserva.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return reservaRepository.count();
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

    protected Reserva getPersistedReserva(Reserva reserva) {
        return reservaRepository.findById(reserva.getId()).orElseThrow();
    }

    protected void assertPersistedReservaToMatchAllProperties(Reserva expectedReserva) {
        assertReservaAllPropertiesEquals(expectedReserva, getPersistedReserva(expectedReserva));
    }

    protected void assertPersistedReservaToMatchUpdatableProperties(Reserva expectedReserva) {
        assertReservaAllUpdatablePropertiesEquals(expectedReserva, getPersistedReserva(expectedReserva));
    }
}
