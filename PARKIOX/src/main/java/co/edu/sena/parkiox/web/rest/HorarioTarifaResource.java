package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.HorarioTarifa;
import co.edu.sena.parkiox.repository.HorarioTarifaRepository;
import co.edu.sena.parkiox.service.HorarioTarifaService;
import co.edu.sena.parkiox.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link co.edu.sena.parkiox.domain.HorarioTarifa}.
 */
@RestController
@RequestMapping("/api/horario-tarifas")
public class HorarioTarifaResource {

    private static final Logger LOG = LoggerFactory.getLogger(HorarioTarifaResource.class);

    private static final String ENTITY_NAME = "horarioTarifa";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final HorarioTarifaService horarioTarifaService;

    private final HorarioTarifaRepository horarioTarifaRepository;

    public HorarioTarifaResource(HorarioTarifaService horarioTarifaService, HorarioTarifaRepository horarioTarifaRepository) {
        this.horarioTarifaService = horarioTarifaService;
        this.horarioTarifaRepository = horarioTarifaRepository;
    }

    /**
     * {@code POST  /horario-tarifas} : Create a new horarioTarifa.
     *
     * @param horarioTarifa the horarioTarifa to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new horarioTarifa, or with status {@code 400 (Bad Request)} if the horarioTarifa already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HorarioTarifa> createHorarioTarifa(@Valid @RequestBody HorarioTarifa horarioTarifa) throws URISyntaxException {
        LOG.debug("REST request to save HorarioTarifa : {}", horarioTarifa);
        if (horarioTarifa.getId() != null) {
            throw new BadRequestAlertException("A new horarioTarifa cannot already have an ID", ENTITY_NAME, "idexists");
        }
        horarioTarifa = horarioTarifaService.save(horarioTarifa);
        return ResponseEntity.created(new URI("/api/horario-tarifas/" + horarioTarifa.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, horarioTarifa.getId().toString()))
            .body(horarioTarifa);
    }

    /**
     * {@code PUT  /horario-tarifas/:id} : Updates an existing horarioTarifa.
     *
     * @param id the id of the horarioTarifa to save.
     * @param horarioTarifa the horarioTarifa to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated horarioTarifa,
     * or with status {@code 400 (Bad Request)} if the horarioTarifa is not valid,
     * or with status {@code 500 (Internal Server Error)} if the horarioTarifa couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HorarioTarifa> updateHorarioTarifa(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HorarioTarifa horarioTarifa
    ) throws URISyntaxException {
        LOG.debug("REST request to update HorarioTarifa : {}, {}", id, horarioTarifa);
        if (horarioTarifa.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, horarioTarifa.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!horarioTarifaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        horarioTarifa = horarioTarifaService.update(horarioTarifa);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, horarioTarifa.getId().toString()))
            .body(horarioTarifa);
    }

    /**
     * {@code PATCH  /horario-tarifas/:id} : Partial updates given fields of an existing horarioTarifa, field will ignore if it is null
     *
     * @param id the id of the horarioTarifa to save.
     * @param horarioTarifa the horarioTarifa to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated horarioTarifa,
     * or with status {@code 400 (Bad Request)} if the horarioTarifa is not valid,
     * or with status {@code 404 (Not Found)} if the horarioTarifa is not found,
     * or with status {@code 500 (Internal Server Error)} if the horarioTarifa couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HorarioTarifa> partialUpdateHorarioTarifa(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HorarioTarifa horarioTarifa
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update HorarioTarifa : {}, {}", id, horarioTarifa);
        if (horarioTarifa.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, horarioTarifa.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!horarioTarifaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HorarioTarifa> result = horarioTarifaService.partialUpdate(horarioTarifa);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, horarioTarifa.getId().toString())
        );
    }

    /**
     * {@code GET  /horario-tarifas} : get all the Horario Tarifas.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Horario Tarifas in body.
     */
    @GetMapping("")
    public List<HorarioTarifa> getAllHorarioTarifas(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all HorarioTarifas");
        if (eagerload) {
            return horarioTarifaService.findAllWithEagerRelationships();
        } else {
            return horarioTarifaService.findAll();
        }
    }

    /**
     * {@code GET  /horario-tarifas/:id} : get the "id" horarioTarifa.
     *
     * @param id the id of the horarioTarifa to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the horarioTarifa, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HorarioTarifa> getHorarioTarifa(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HorarioTarifa : {}", id);
        Optional<HorarioTarifa> horarioTarifa = horarioTarifaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(horarioTarifa);
    }

    /**
     * {@code DELETE  /horario-tarifas/:id} : delete the "id" horarioTarifa.
     *
     * @param id the id of the horarioTarifa to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHorarioTarifa(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HorarioTarifa : {}", id);
        horarioTarifaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
