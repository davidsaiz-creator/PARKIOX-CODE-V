package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.FotoEspacio;
import co.edu.sena.parkiox.repository.FotoEspacioRepository;
import co.edu.sena.parkiox.service.FotoEspacioService;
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
 * REST controller for managing {@link co.edu.sena.parkiox.domain.FotoEspacio}.
 */
@RestController
@RequestMapping("/api/foto-espacios")
public class FotoEspacioResource {

    private static final Logger LOG = LoggerFactory.getLogger(FotoEspacioResource.class);

    private static final String ENTITY_NAME = "fotoEspacio";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final FotoEspacioService fotoEspacioService;

    private final FotoEspacioRepository fotoEspacioRepository;

    public FotoEspacioResource(FotoEspacioService fotoEspacioService, FotoEspacioRepository fotoEspacioRepository) {
        this.fotoEspacioService = fotoEspacioService;
        this.fotoEspacioRepository = fotoEspacioRepository;
    }

    /**
     * {@code POST  /foto-espacios} : Create a new fotoEspacio.
     *
     * @param fotoEspacio the fotoEspacio to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fotoEspacio, or with status {@code 400 (Bad Request)} if the fotoEspacio already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FotoEspacio> createFotoEspacio(@Valid @RequestBody FotoEspacio fotoEspacio) throws URISyntaxException {
        LOG.debug("REST request to save FotoEspacio : {}", fotoEspacio);
        if (fotoEspacio.getId() != null) {
            throw new BadRequestAlertException("A new fotoEspacio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fotoEspacio = fotoEspacioService.save(fotoEspacio);
        return ResponseEntity.created(new URI("/api/foto-espacios/" + fotoEspacio.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, fotoEspacio.getId().toString()))
            .body(fotoEspacio);
    }

    /**
     * {@code PUT  /foto-espacios/:id} : Updates an existing fotoEspacio.
     *
     * @param id the id of the fotoEspacio to save.
     * @param fotoEspacio the fotoEspacio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fotoEspacio,
     * or with status {@code 400 (Bad Request)} if the fotoEspacio is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fotoEspacio couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FotoEspacio> updateFotoEspacio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FotoEspacio fotoEspacio
    ) throws URISyntaxException {
        LOG.debug("REST request to update FotoEspacio : {}, {}", id, fotoEspacio);
        if (fotoEspacio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fotoEspacio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fotoEspacioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fotoEspacio = fotoEspacioService.update(fotoEspacio);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, fotoEspacio.getId().toString()))
            .body(fotoEspacio);
    }

    /**
     * {@code PATCH  /foto-espacios/:id} : Partial updates given fields of an existing fotoEspacio, field will ignore if it is null
     *
     * @param id the id of the fotoEspacio to save.
     * @param fotoEspacio the fotoEspacio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fotoEspacio,
     * or with status {@code 400 (Bad Request)} if the fotoEspacio is not valid,
     * or with status {@code 404 (Not Found)} if the fotoEspacio is not found,
     * or with status {@code 500 (Internal Server Error)} if the fotoEspacio couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FotoEspacio> partialUpdateFotoEspacio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FotoEspacio fotoEspacio
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FotoEspacio : {}, {}", id, fotoEspacio);
        if (fotoEspacio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fotoEspacio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fotoEspacioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FotoEspacio> result = fotoEspacioService.partialUpdate(fotoEspacio);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, fotoEspacio.getId().toString())
        );
    }

    /**
     * {@code GET  /foto-espacios} : get all the Foto Espacios.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Foto Espacios in body.
     */
    @GetMapping("")
    public List<FotoEspacio> getAllFotoEspacios(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all FotoEspacios");
        if (eagerload) {
            return fotoEspacioService.findAllWithEagerRelationships();
        } else {
            return fotoEspacioService.findAll();
        }
    }

    /**
     * {@code GET  /foto-espacios/:id} : get the "id" fotoEspacio.
     *
     * @param id the id of the fotoEspacio to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fotoEspacio, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FotoEspacio> getFotoEspacio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FotoEspacio : {}", id);
        Optional<FotoEspacio> fotoEspacio = fotoEspacioService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fotoEspacio);
    }

    /**
     * {@code DELETE  /foto-espacios/:id} : delete the "id" fotoEspacio.
     *
     * @param id the id of the fotoEspacio to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFotoEspacio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FotoEspacio : {}", id);
        fotoEspacioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
