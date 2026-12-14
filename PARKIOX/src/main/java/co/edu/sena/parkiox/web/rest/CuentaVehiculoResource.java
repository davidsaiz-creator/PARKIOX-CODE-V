package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.CuentaVehiculo;
import co.edu.sena.parkiox.repository.CuentaVehiculoRepository;
import co.edu.sena.parkiox.service.CuentaVehiculoService;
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
 * REST controller for managing {@link co.edu.sena.parkiox.domain.CuentaVehiculo}.
 */
@RestController
@RequestMapping("/api/cuenta-vehiculos")
public class CuentaVehiculoResource {

    private static final Logger LOG = LoggerFactory.getLogger(CuentaVehiculoResource.class);

    private static final String ENTITY_NAME = "cuentaVehiculo";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final CuentaVehiculoService cuentaVehiculoService;

    private final CuentaVehiculoRepository cuentaVehiculoRepository;

    public CuentaVehiculoResource(CuentaVehiculoService cuentaVehiculoService, CuentaVehiculoRepository cuentaVehiculoRepository) {
        this.cuentaVehiculoService = cuentaVehiculoService;
        this.cuentaVehiculoRepository = cuentaVehiculoRepository;
    }

    /**
     * {@code POST  /cuenta-vehiculos} : Create a new cuentaVehiculo.
     *
     * @param cuentaVehiculo the cuentaVehiculo to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new cuentaVehiculo, or with status {@code 400 (Bad Request)} if the cuentaVehiculo already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CuentaVehiculo> createCuentaVehiculo(@Valid @RequestBody CuentaVehiculo cuentaVehiculo)
        throws URISyntaxException {
        LOG.debug("REST request to save CuentaVehiculo : {}", cuentaVehiculo);
        if (cuentaVehiculo.getId() != null) {
            throw new BadRequestAlertException("A new cuentaVehiculo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        cuentaVehiculo = cuentaVehiculoService.save(cuentaVehiculo);
        return ResponseEntity.created(new URI("/api/cuenta-vehiculos/" + cuentaVehiculo.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, cuentaVehiculo.getId().toString()))
            .body(cuentaVehiculo);
    }

    /**
     * {@code PUT  /cuenta-vehiculos/:id} : Updates an existing cuentaVehiculo.
     *
     * @param id the id of the cuentaVehiculo to save.
     * @param cuentaVehiculo the cuentaVehiculo to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cuentaVehiculo,
     * or with status {@code 400 (Bad Request)} if the cuentaVehiculo is not valid,
     * or with status {@code 500 (Internal Server Error)} if the cuentaVehiculo couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CuentaVehiculo> updateCuentaVehiculo(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CuentaVehiculo cuentaVehiculo
    ) throws URISyntaxException {
        LOG.debug("REST request to update CuentaVehiculo : {}, {}", id, cuentaVehiculo);
        if (cuentaVehiculo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cuentaVehiculo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cuentaVehiculoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        cuentaVehiculo = cuentaVehiculoService.update(cuentaVehiculo);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, cuentaVehiculo.getId().toString()))
            .body(cuentaVehiculo);
    }

    /**
     * {@code PATCH  /cuenta-vehiculos/:id} : Partial updates given fields of an existing cuentaVehiculo, field will ignore if it is null
     *
     * @param id the id of the cuentaVehiculo to save.
     * @param cuentaVehiculo the cuentaVehiculo to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cuentaVehiculo,
     * or with status {@code 400 (Bad Request)} if the cuentaVehiculo is not valid,
     * or with status {@code 404 (Not Found)} if the cuentaVehiculo is not found,
     * or with status {@code 500 (Internal Server Error)} if the cuentaVehiculo couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CuentaVehiculo> partialUpdateCuentaVehiculo(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CuentaVehiculo cuentaVehiculo
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CuentaVehiculo : {}, {}", id, cuentaVehiculo);
        if (cuentaVehiculo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cuentaVehiculo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cuentaVehiculoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CuentaVehiculo> result = cuentaVehiculoService.partialUpdate(cuentaVehiculo);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, cuentaVehiculo.getId().toString())
        );
    }

    /**
     * {@code GET  /cuenta-vehiculos} : get all the Cuenta Vehiculos.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Cuenta Vehiculos in body.
     */
    @GetMapping("")
    public List<CuentaVehiculo> getAllCuentaVehiculos(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all CuentaVehiculos");
        if (eagerload) {
            return cuentaVehiculoService.findAllWithEagerRelationships();
        } else {
            return cuentaVehiculoService.findAll();
        }
    }

    /**
     * {@code GET  /cuenta-vehiculos/:id} : get the "id" cuentaVehiculo.
     *
     * @param id the id of the cuentaVehiculo to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the cuentaVehiculo, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CuentaVehiculo> getCuentaVehiculo(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CuentaVehiculo : {}", id);
        Optional<CuentaVehiculo> cuentaVehiculo = cuentaVehiculoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(cuentaVehiculo);
    }

    /**
     * {@code DELETE  /cuenta-vehiculos/:id} : delete the "id" cuentaVehiculo.
     *
     * @param id the id of the cuentaVehiculo to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCuentaVehiculo(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CuentaVehiculo : {}", id);
        cuentaVehiculoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
