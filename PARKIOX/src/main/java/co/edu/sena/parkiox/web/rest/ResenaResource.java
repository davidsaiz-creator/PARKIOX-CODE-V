package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Resena;
import co.edu.sena.parkiox.repository.ResenaRepository;
import co.edu.sena.parkiox.service.ResenaService;
import co.edu.sena.parkiox.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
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

@RestController
@RequestMapping("/api/resenas")
public class ResenaResource {

    private static final Logger LOG = LoggerFactory.getLogger(ResenaResource.class);

    private static final String ENTITY_NAME = "resena";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ResenaService resenaService;

    private final ResenaRepository resenaRepository;

    public ResenaResource(ResenaService resenaService, ResenaRepository resenaRepository) {
        this.resenaService = resenaService;
        this.resenaRepository = resenaRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Resena> createResena(@Valid @RequestBody Resena resena) throws Exception {
        LOG.debug("REST request to save Resena : {}", resena);
        if (resena.getId() != null) {
            throw new BadRequestAlertException("A new resena cannot already have an ID", ENTITY_NAME, "idexists");
        }
        resena = resenaService.save(resena);
        return ResponseEntity.created(new URI("/api/resenas/" + resena.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, resena.getId().toString()))
            .body(resena);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Resena> updateResena(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Resena resena
    ) {
        LOG.debug("REST request to update Resena : {}, {}", id, resena);
        if (resena.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, resena.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!resenaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        resena = resenaService.update(resena);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, resena.getId().toString()))
            .body(resena);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Resena> partialUpdateResena(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Resena resena
    ) {
        LOG.debug("REST request to partial update Resena partially : {}, {}", id, resena);
        if (resena.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, resena.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!resenaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<Resena> result = resenaService.partialUpdate(resena);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, resena.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<List<Resena>> getAllResenas(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Resenas");
        final Page<Resena> page = resenaRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Resena> getResena(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Resena : {}", id);
        Optional<Resena> resena = resenaRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(resena);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteResena(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Resena : {}", id);
        resenaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
