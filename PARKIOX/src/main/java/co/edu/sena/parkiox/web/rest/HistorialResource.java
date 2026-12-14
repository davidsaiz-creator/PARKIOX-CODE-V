package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Historial;
import co.edu.sena.parkiox.repository.HistorialRepository;
import co.edu.sena.parkiox.service.HistorialService;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link co.edu.sena.parkiox.domain.Historial}.
 */
@RestController
@RequestMapping("/api/historials")
public class HistorialResource {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialResource.class);

    private static final String ENTITY_NAME = "historial";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final HistorialService historialService;

    private final HistorialRepository historialRepository;

    public HistorialResource(HistorialService historialService, HistorialRepository historialRepository) {
        this.historialService = historialService;
        this.historialRepository = historialRepository;
    }

    /**
     * {@code POST  /historials} : Create a new historial.
     *
     * @param historial the historial to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new historial, or with status {@code 400 (Bad Request)} if the historial already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Historial> createHistorial(@Valid @RequestBody Historial historial) throws URISyntaxException {
        LOG.debug("REST request to save Historial : {}", historial);
        if (historial.getId() != null) {
            throw new BadRequestAlertException("A new historial cannot already have an ID", ENTITY_NAME, "idexists");
        }
        historial = historialService.save(historial);
        return ResponseEntity.created(new URI("/api/historials/" + historial.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, historial.getId().toString()))
            .body(historial);
    }

    /**
     * {@code PUT  /historials/:id} : Updates an existing historial.
     *
     * @param id the id of the historial to save.
     * @param historial the historial to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historial,
     * or with status {@code 400 (Bad Request)} if the historial is not valid,
     * or with status {@code 500 (Internal Server Error)} if the historial couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Historial> updateHistorial(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Historial historial
    ) throws URISyntaxException {
        LOG.debug("REST request to update Historial : {}, {}", id, historial);
        if (historial.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historial.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        historial = historialService.update(historial);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, historial.getId().toString()))
            .body(historial);
    }

    /**
     * {@code PATCH  /historials/:id} : Partial updates given fields of an existing historial, field will ignore if it is null
     *
     * @param id the id of the historial to save.
     * @param historial the historial to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historial,
     * or with status {@code 400 (Bad Request)} if the historial is not valid,
     * or with status {@code 404 (Not Found)} if the historial is not found,
     * or with status {@code 500 (Internal Server Error)} if the historial couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Historial> partialUpdateHistorial(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Historial historial
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Historial : {}, {}", id, historial);
        if (historial.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historial.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Historial> result = historialService.partialUpdate(historial);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, historial.getId().toString())
        );
    }

    /**
     * {@code GET  /historials} : get all the Historials.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Historials in body.
     */
    @GetMapping("")
    public ResponseEntity<List<Historial>> getAllHistorials(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of Historials");
        Page<Historial> page;
        if (eagerload) {
            page = historialService.findAllWithEagerRelationships(pageable);
        } else {
            page = historialService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /historials/:id} : get the "id" historial.
     *
     * @param id the id of the historial to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the historial, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Historial> getHistorial(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Historial : {}", id);
        Optional<Historial> historial = historialService.findOne(id);
        return ResponseUtil.wrapOrNotFound(historial);
    }

    /**
     * {@code DELETE  /historials/:id} : delete the "id" historial.
     *
     * @param id the id of the historial to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistorial(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Historial : {}", id);
        historialService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
