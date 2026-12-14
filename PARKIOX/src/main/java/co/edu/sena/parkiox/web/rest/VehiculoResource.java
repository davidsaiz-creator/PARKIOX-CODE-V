package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Vehiculo;
import co.edu.sena.parkiox.repository.VehiculoRepository;
import co.edu.sena.parkiox.service.VehiculoService;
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
@RequestMapping("/api/vehiculos")
public class VehiculoResource {

    private static final Logger LOG = LoggerFactory.getLogger(VehiculoResource.class);

    private static final String ENTITY_NAME = "vehiculo";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final VehiculoService vehiculoService;

    private final VehiculoRepository vehiculoRepository;

    public VehiculoResource(VehiculoService vehiculoService, VehiculoRepository vehiculoRepository) {
        this.vehiculoService = vehiculoService;
        this.vehiculoRepository = vehiculoRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Vehiculo> createVehiculo(@Valid @RequestBody Vehiculo vehiculo) throws Exception {
        LOG.debug("REST request to save Vehiculo : {}", vehiculo);
        if (vehiculo.getId() != null) {
            throw new BadRequestAlertException("A new vehiculo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        vehiculo = vehiculoService.save(vehiculo);
        return ResponseEntity.created(new URI("/api/vehiculos/" + vehiculo.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, vehiculo.getId().toString()))
            .body(vehiculo);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Vehiculo> updateVehiculo(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Vehiculo vehiculo
    ) {
        LOG.debug("REST request to update Vehiculo : {}, {}", id, vehiculo);
        if (vehiculo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, vehiculo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!vehiculoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        vehiculo = vehiculoService.update(vehiculo);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, vehiculo.getId().toString()))
            .body(vehiculo);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Vehiculo> partialUpdateVehiculo(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Vehiculo vehiculo
    ) {
        LOG.debug("REST request to partial update Vehiculo partially : {}, {}", id, vehiculo);
        if (vehiculo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, vehiculo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!vehiculoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<Vehiculo> result = vehiculoService.partialUpdate(vehiculo);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, vehiculo.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<List<Vehiculo>> getAllVehiculos(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Vehiculos");
        final Page<Vehiculo> page = vehiculoRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Vehiculo> getVehiculo(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Vehiculo : {}", id);
        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(vehiculo);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteVehiculo(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Vehiculo : {}", id);
        vehiculoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
