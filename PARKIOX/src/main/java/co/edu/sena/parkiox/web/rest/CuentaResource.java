package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Cuenta;
import co.edu.sena.parkiox.repository.CuentaRepository;
import co.edu.sena.parkiox.service.CuentaService;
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
 * REST controller for managing {@link co.edu.sena.parkiox.domain.Cuenta}.
 */
@RestController
@RequestMapping("/api/cuentas")
public class CuentaResource {

    private static final Logger LOG = LoggerFactory.getLogger(CuentaResource.class);

    private static final String ENTITY_NAME = "cuenta";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final CuentaService cuentaService;

    private final CuentaRepository cuentaRepository;

    public CuentaResource(CuentaService cuentaService, CuentaRepository cuentaRepository) {
        this.cuentaService = cuentaService;
        this.cuentaRepository = cuentaRepository;
    }

    /**
     * {@code POST  /cuentas} : Create a new cuenta.
     *
     * @param cuenta the cuenta to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new cuenta, or with status {@code 400 (Bad Request)} if the cuenta already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Cuenta> createCuenta(@Valid @RequestBody Cuenta cuenta) throws URISyntaxException {
        LOG.debug("REST request to save Cuenta : {}", cuenta);
        if (cuenta.getId() != null) {
            throw new BadRequestAlertException("A new cuenta cannot already have an ID", ENTITY_NAME, "idexists");
        }
        cuenta = cuentaService.save(cuenta);
        return ResponseEntity.created(new URI("/api/cuentas/" + cuenta.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, cuenta.getId().toString()))
            .body(cuenta);
    }

    /**
     * {@code PUT  /cuentas/:id} : Updates an existing cuenta.
     *
     * @param id the id of the cuenta to save.
     * @param cuenta the cuenta to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cuenta,
     * or with status {@code 400 (Bad Request)} if the cuenta is not valid,
     * or with status {@code 500 (Internal Server Error)} if the cuenta couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Cuenta> updateCuenta(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Cuenta cuenta
    ) throws URISyntaxException {
        LOG.debug("REST request to update Cuenta : {}, {}", id, cuenta);
        if (cuenta.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cuenta.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cuentaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        cuenta = cuentaService.update(cuenta);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, cuenta.getId().toString()))
            .body(cuenta);
    }

    /**
     * {@code PATCH  /cuentas/:id} : Partial updates given fields of an existing cuenta, field will ignore if it is null
     *
     * @param id the id of the cuenta to save.
     * @param cuenta the cuenta to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cuenta,
     * or with status {@code 400 (Bad Request)} if the cuenta is not valid,
     * or with status {@code 404 (Not Found)} if the cuenta is not found,
     * or with status {@code 500 (Internal Server Error)} if the cuenta couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Cuenta> partialUpdateCuenta(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Cuenta cuenta
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Cuenta : {}, {}", id, cuenta);
        if (cuenta.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cuenta.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cuentaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Cuenta> result = cuentaService.partialUpdate(cuenta);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, cuenta.getId().toString())
        );
    }

    /**
     * {@code GET  /cuentas} : get all the Cuentas.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Cuentas in body.
     */
    @GetMapping("")
    public List<Cuenta> getAllCuentas(@RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload) {
        LOG.debug("REST request to get all Cuentas");
        if (eagerload) {
            return cuentaService.findAllWithEagerRelationships();
        } else {
            return cuentaService.findAll();
        }
    }

    /**
     * {@code GET  /cuentas/:id} : get the "id" cuenta.
     *
     * @param id the id of the cuenta to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the cuenta, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> getCuenta(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Cuenta : {}", id);
        Optional<Cuenta> cuenta = cuentaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(cuenta);
    }

    /**
     * {@code DELETE  /cuentas/:id} : delete the "id" cuenta.
     *
     * @param id the id of the cuenta to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCuenta(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Cuenta : {}", id);
        cuentaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
