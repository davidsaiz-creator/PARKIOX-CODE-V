package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.SitioRepository;
import co.edu.sena.parkiox.service.SitioService;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link co.edu.sena.parkiox.domain.Sitio}.
 */
@RestController
@RequestMapping("/api/sitios")
public class SitioResource {

    private static final Logger LOG = LoggerFactory.getLogger(SitioResource.class);

    private static final String ENTITY_NAME = "sitio";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SitioService sitioService;

    private final SitioRepository sitioRepository;

    public SitioResource(SitioService sitioService, SitioRepository sitioRepository) {
        this.sitioService = sitioService;
        this.sitioRepository = sitioRepository;
    }

    /**
     * {@code POST  /sitios} : Create a new sitio.
     *
     * @param sitio the sitio to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new sitio, or with status {@code 400 (Bad Request)} if the sitio has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Sitio> createSitio(@Valid @RequestBody Sitio sitio) throws URISyntaxException {
        LOG.debug("REST request to save Sitio : {}", sitio);
        if (sitio.getId() != null) {
            throw new BadRequestAlertException("A new sitio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        sitio = sitioService.save(sitio);
        return ResponseEntity.created(new URI("/api/sitios/" + sitio.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, sitio.getId().toString()))
            .body(sitio);
    }

    /**
     * {@code PUT  /sitios/:id} : Updates an existing sitio.
     *
     * @param id the id of the sitio to save.
     * @param sitio the sitio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sitio,
     * or with status {@code 400 (Bad Request)} if the sitio is not valid,
     * or with status {@code 500 (Internal Server Error)} if the sitio couldn't be updated.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Sitio> updateSitio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Sitio sitio
    ) {
        LOG.debug("REST request to update Sitio : {}, {}", id, sitio);
        if (sitio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sitio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sitioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        sitio = sitioService.update(sitio);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sitio.getId().toString()))
            .body(sitio);
    }

    /**
     * {@code PATCH  /sitios/:id} : Partial updates given fields of an existing sitio, field will ignore if it is null
     *
     * @param id the id of the sitio to save.
     * @param sitio the sitio to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sitio,
     * or with status {@code 400 (Bad Request)} if the sitio is not valid,
     * or with status {@code 404 (Not Found)} if the sitio is not found,
     * or with status {@code 500 (Internal Server Error)} if the sitio couldn't be updated.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Sitio> partialUpdateSitio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Sitio sitio
    ) {
        LOG.debug("REST request to partial update Sitio partially : {}, {}", id, sitio);
        if (sitio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sitio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sitioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Sitio> result = sitioService.partialUpdate(sitio);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sitio.getId().toString())
        );
    }

    /**
     * {@code GET  /sitios} : get all the sitios.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of sitios in body.
     */
    @GetMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Sitio>> getAllSitios(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Sitios");
        final Page<Sitio> page = sitioRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /sitios/:id} : get the "id" sitio.
     *
     * @param id the id of the sitio to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the sitio, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Sitio> getSitio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Sitio : {}", id);
        Optional<Sitio> sitio = sitioRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(sitio);
    }

    /**
     * {@code DELETE  /sitios/:id} : delete the "id" sitio.
     *
     * @param id the id of the sitio to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteSitio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Sitio : {}", id);
        sitioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
