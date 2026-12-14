package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.Favorito;
import co.edu.sena.parkiox.repository.FavoritoRepository;
import co.edu.sena.parkiox.service.FavoritoService;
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
@RequestMapping("/api/favoritos")
public class FavoritoResource {

    private static final Logger LOG = LoggerFactory.getLogger(FavoritoResource.class);

    private static final String ENTITY_NAME = "favorito";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FavoritoService favoritoService;

    private final FavoritoRepository favoritoRepository;

    public FavoritoResource(FavoritoService favoritoService, FavoritoRepository favoritoRepository) {
        this.favoritoService = favoritoService;
        this.favoritoRepository = favoritoRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Favorito> createFavorito(@Valid @RequestBody Favorito favorito) throws Exception {
        LOG.debug("REST request to save Favorito : {}", favorito);
        if (favorito.getId() != null) {
            throw new BadRequestAlertException("A new favorito cannot already have an ID", ENTITY_NAME, "idexists");
        }
        favorito = favoritoService.save(favorito);
        return ResponseEntity.created(new URI("/api/favoritos/" + favorito.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, favorito.getId().toString()))
            .body(favorito);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Favorito> updateFavorito(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Favorito favorito
    ) {
        LOG.debug("REST request to update Favorito : {}, {}", id, favorito);
        if (favorito.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, favorito.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!favoritoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        favorito = favoritoService.update(favorito);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, favorito.getId().toString()))
            .body(favorito);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Favorito> partialUpdateFavorito(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Favorito favorito
    ) {
        LOG.debug("REST request to partial update Favorito partially : {}, {}", id, favorito);
        if (favorito.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, favorito.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!favoritoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<Favorito> result = favoritoService.partialUpdate(favorito);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, favorito.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<List<Favorito>> getAllFavoritos(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Favoritos");
        final Page<Favorito> page = favoritoRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Favorito> getFavorito(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Favorito : {}", id);
        Optional<Favorito> favorito = favoritoRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(favorito);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ARRENDATARIO', 'ROLE_ADMIN')")
    public ResponseEntity<Void> deleteFavorito(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Favorito : {}", id);
        favoritoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
