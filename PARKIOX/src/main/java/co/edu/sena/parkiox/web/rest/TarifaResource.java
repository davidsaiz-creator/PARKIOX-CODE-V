package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Tarifa;
import co.edu.sena.parkiox.repository.TarifaRepository;
import co.edu.sena.parkiox.service.TarifaService;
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
@RequestMapping("/api/tarifas")
public class TarifaResource {

    private static final Logger LOG = LoggerFactory.getLogger(TarifaResource.class);

    private static final String ENTITY_NAME = "tarifa";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TarifaService tarifaService;

    private final TarifaRepository tarifaRepository;

    public TarifaResource(TarifaService tarifaService, TarifaRepository tarifaRepository) {
        this.tarifaService = tarifaService;
        this.tarifaRepository = tarifaRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Tarifa> createTarifa(@Valid @RequestBody Tarifa tarifa) throws Exception {
        LOG.debug("REST request to save Tarifa : {}", tarifa);
        if (tarifa.getId() != null) {
            throw new BadRequestAlertException("A new tarifa cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tarifa = tarifaService.save(tarifa);
        return ResponseEntity.created(new URI("/api/tarifas/" + tarifa.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tarifa.getId().toString()))
            .body(tarifa);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Tarifa> updateTarifa(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Tarifa tarifa
    ) {
        LOG.debug("REST request to update Tarifa : {}, {}", id, tarifa);
        if (tarifa.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tarifa.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!tarifaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        tarifa = tarifaService.update(tarifa);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tarifa.getId().toString()))
            .body(tarifa);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Tarifa> partialUpdateTarifa(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Tarifa tarifa
    ) {
        LOG.debug("REST request to partial update Tarifa partially : {}, {}", id, tarifa);
        if (tarifa.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tarifa.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!tarifaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<Tarifa> result = tarifaService.partialUpdate(tarifa);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tarifa.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Tarifa>> getAllTarifas(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Tarifas");
        final Page<Tarifa> page = tarifaRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Tarifa> getTarifa(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Tarifa : {}", id);
        Optional<Tarifa> tarifa = tarifaRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(tarifa);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDADOR', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteTarifa(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Tarifa : {}", id);
        tarifaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
