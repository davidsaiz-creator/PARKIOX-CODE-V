package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.repository.EspacioRepository;
import co.edu.sena.parkiox.service.EspacioService;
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
@RequestMapping("/api/espacios")
public class EspacioResource {

    private static final Logger LOG = LoggerFactory.getLogger(EspacioResource.class);

    private static final String ENTITY_NAME = "espacio";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final EspacioService espacioService;

    private final EspacioRepository espacioRepository;

    public EspacioResource(EspacioService espacioService, EspacioRepository espacioRepository) {
        this.espacioService = espacioService;
        this.espacioRepository = espacioRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Espacio> createEspacio(@Valid @RequestBody Espacio espacio) throws Exception {
        LOG.debug("REST request to save Espacio : {}", espacio);
        if (espacio.getId() != null) {
            throw new BadRequestAlertException("A new espacio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        espacio = espacioService.save(espacio);
        return ResponseEntity.created(new URI("/api/espacios/" + espacio.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, espacio.getId().toString()))
            .body(espacio);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Espacio> updateEspacio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Espacio espacio
    ) {
        LOG.debug("REST request to update Espacio : {}, {}", id, espacio);
        if (espacio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, espacio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!espacioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        espacio = espacioService.update(espacio);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, espacio.getId().toString()))
            .body(espacio);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Espacio> partialUpdateEspacio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Espacio espacio
    ) {
        LOG.debug("REST request to partial update Espacio partially : {}, {}", id, espacio);
        if (espacio.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, espacio.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!espacioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<Espacio> result = espacioService.partialUpdate(espacio);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, espacio.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Espacio>> getAllEspacios(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Espacios");
        final Page<Espacio> page = espacioRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Espacio> getEspacio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Espacio : {}", id);
        Optional<Espacio> espacio = espacioRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(espacio);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteEspacio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Espacio : {}", id);
        espacioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
