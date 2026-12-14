package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.FotoSitio;
import co.edu.sena.parkiox.repository.FotoSitioRepository;
import co.edu.sena.parkiox.service.FotoSitioService;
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
 * REST controller for managing {@link co.edu.sena.parkiox.domain.FotoSitio}.
 */
@RestController
@RequestMapping("/api/foto-sitios")
public class FotoSitioResource {

    private static final Logger LOG = LoggerFactory.getLogger(FotoSitioResource.class);

    private static final String ENTITY_NAME = "fotoSitio";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final FotoSitioService fotoSitioService;

    private final FotoSitioRepository fotoSitioRepository;

    public FotoSitioResource(FotoSitioService fotoSitioService, FotoSitioRepository fotoSitioRepository) {
        this.fotoSitioService = fotoSitioService;
        this.fotoSitioRepository = fotoSitioRepository;
    }

    /**
     * {@code POST  /foto-sitios} : Create a new fotoSitio.
     *
     * @param fotoSitio the fotoSitio to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fotoSitio, or with status {@code 400 (Bad Request)} if the fotoSitio already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FotoSitio> createFotoSitio(@Valid @RequestBody FotoSitio fotoSitio) throws URISyntaxException {
        LOG.debug("REST request to save FotoSitio : {}", fotoSitio);
        if (fotoSitio.getId() != null) {
            throw new BadRequestAlertException("A new fotoSitio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fotoSitio = fotoSitioService.save(fotoSitio);
        return ResponseEntity.created(new URI("/api/foto-sitios/" + fotoSitio.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, fotoSitio.getId().toString()))
            .body(fotoSitio);
    }

    /**
     * {@code PUT  /foto-sitios/:id} : Updates an existing fotoSitio.
     *
     * @param id the id of the fotoSitio to save.
     * @param fotoSitio the fotoSitio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fotoSitio,
     * or with status {@code 400 (Bad Request)} if the fotoSitio is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fotoSitio couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FotoSitio> updateFotoSitio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FotoSitio fotoSitio
    ) throws URISyntaxException {
        LOG.debug("REST request to update FotoSitio : {}, {}", id, fotoSitio);
        if (fotoSitio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fotoSitio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fotoSitioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fotoSitio = fotoSitioService.update(fotoSitio);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, fotoSitio.getId().toString()))
            .body(fotoSitio);
    }

    /**
     * {@code PATCH  /foto-sitios/:id} : Partial updates given fields of an existing fotoSitio, field will ignore if it is null
     *
     * @param id the id of the fotoSitio to save.
     * @param fotoSitio the fotoSitio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fotoSitio,
     * or with status {@code 400 (Bad Request)} if the fotoSitio is not valid,
     * or with status {@code 404 (Not Found)} if the fotoSitio is not found,
     * or with status {@code 500 (Internal Server Error)} if the fotoSitio couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FotoSitio> partialUpdateFotoSitio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FotoSitio fotoSitio
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FotoSitio : {}, {}", id, fotoSitio);
        if (fotoSitio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fotoSitio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fotoSitioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FotoSitio> result = fotoSitioService.partialUpdate(fotoSitio);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, fotoSitio.getId().toString())
        );
    }

    /**
     * {@code GET  /foto-sitios} : get all the Foto Sitios.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Foto Sitios in body.
     */
    @GetMapping("")
    public List<FotoSitio> getAllFotoSitios(@RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload) {
        LOG.debug("REST request to get all FotoSitios");
        if (eagerload) {
            return fotoSitioService.findAllWithEagerRelationships();
        } else {
            return fotoSitioService.findAll();
        }
    }

    /**
     * {@code GET  /foto-sitios/:id} : get the "id" fotoSitio.
     *
     * @param id the id of the fotoSitio to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fotoSitio, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FotoSitio> getFotoSitio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FotoSitio : {}", id);
        Optional<FotoSitio> fotoSitio = fotoSitioService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fotoSitio);
    }

    /**
     * {@code DELETE  /foto-sitios/:id} : delete the "id" fotoSitio.
     *
     * @param id the id of the fotoSitio to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFotoSitio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FotoSitio : {}", id);
        fotoSitioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
