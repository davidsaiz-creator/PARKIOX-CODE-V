package co.edu.sena.parkiox.web.rest;

import co.edu.sena.parkiox.domain.RegistroEntradaSalida;
import co.edu.sena.parkiox.repository.RegistroEntradaSalidaRepository;
import co.edu.sena.parkiox.service.RegistroEntradaSalidaService;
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
 * REST controller for managing {@link co.edu.sena.parkiox.domain.RegistroEntradaSalida}.
 */
@RestController
@RequestMapping("/api/registro-entrada-salidas")
public class RegistroEntradaSalidaResource {

    private static final Logger LOG = LoggerFactory.getLogger(RegistroEntradaSalidaResource.class);

    private static final String ENTITY_NAME = "registroEntradaSalida";

    @Value("${jhipster.clientApp.name:parkiox}")
    private String applicationName;

    private final RegistroEntradaSalidaService registroEntradaSalidaService;

    private final RegistroEntradaSalidaRepository registroEntradaSalidaRepository;

    public RegistroEntradaSalidaResource(
        RegistroEntradaSalidaService registroEntradaSalidaService,
        RegistroEntradaSalidaRepository registroEntradaSalidaRepository
    ) {
        this.registroEntradaSalidaService = registroEntradaSalidaService;
        this.registroEntradaSalidaRepository = registroEntradaSalidaRepository;
    }

    /**
     * {@code POST  /registro-entrada-salidas} : Create a new registroEntradaSalida.
     *
     * @param registroEntradaSalida the registroEntradaSalida to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new registroEntradaSalida, or with status {@code 400 (Bad Request)} if the registroEntradaSalida already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RegistroEntradaSalida> createRegistroEntradaSalida(
        @Valid @RequestBody RegistroEntradaSalida registroEntradaSalida
    ) throws URISyntaxException {
        LOG.debug("REST request to save RegistroEntradaSalida : {}", registroEntradaSalida);
        if (registroEntradaSalida.getId() != null) {
            throw new BadRequestAlertException("A new registroEntradaSalida cannot already have an ID", ENTITY_NAME, "idexists");
        }
        registroEntradaSalida = registroEntradaSalidaService.save(registroEntradaSalida);
        return ResponseEntity.created(new URI("/api/registro-entrada-salidas/" + registroEntradaSalida.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, registroEntradaSalida.getId().toString()))
            .body(registroEntradaSalida);
    }

    /**
     * {@code PUT  /registro-entrada-salidas/:id} : Updates an existing registroEntradaSalida.
     *
     * @param id the id of the registroEntradaSalida to save.
     * @param registroEntradaSalida the registroEntradaSalida to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated registroEntradaSalida,
     * or with status {@code 400 (Bad Request)} if the registroEntradaSalida is not valid,
     * or with status {@code 500 (Internal Server Error)} if the registroEntradaSalida couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RegistroEntradaSalida> updateRegistroEntradaSalida(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RegistroEntradaSalida registroEntradaSalida
    ) throws URISyntaxException {
        LOG.debug("REST request to update RegistroEntradaSalida : {}, {}", id, registroEntradaSalida);
        if (registroEntradaSalida.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, registroEntradaSalida.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!registroEntradaSalidaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        registroEntradaSalida = registroEntradaSalidaService.update(registroEntradaSalida);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, registroEntradaSalida.getId().toString()))
            .body(registroEntradaSalida);
    }

    /**
     * {@code PATCH  /registro-entrada-salidas/:id} : Partial updates given fields of an existing registroEntradaSalida, field will ignore if it is null
     *
     * @param id the id of the registroEntradaSalida to save.
     * @param registroEntradaSalida the registroEntradaSalida to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated registroEntradaSalida,
     * or with status {@code 400 (Bad Request)} if the registroEntradaSalida is not valid,
     * or with status {@code 404 (Not Found)} if the registroEntradaSalida is not found,
     * or with status {@code 500 (Internal Server Error)} if the registroEntradaSalida couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RegistroEntradaSalida> partialUpdateRegistroEntradaSalida(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RegistroEntradaSalida registroEntradaSalida
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RegistroEntradaSalida : {}, {}", id, registroEntradaSalida);
        if (registroEntradaSalida.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, registroEntradaSalida.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!registroEntradaSalidaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RegistroEntradaSalida> result = registroEntradaSalidaService.partialUpdate(registroEntradaSalida);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, registroEntradaSalida.getId().toString())
        );
    }

    /**
     * {@code GET  /registro-entrada-salidas} : get all the Registro Entrada Salidas.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Registro Entrada Salidas in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RegistroEntradaSalida>> getAllRegistroEntradaSalidas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of RegistroEntradaSalidas");
        Page<RegistroEntradaSalida> page;
        if (eagerload) {
            page = registroEntradaSalidaService.findAllWithEagerRelationships(pageable);
        } else {
            page = registroEntradaSalidaService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /registro-entrada-salidas/:id} : get the "id" registroEntradaSalida.
     *
     * @param id the id of the registroEntradaSalida to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the registroEntradaSalida, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RegistroEntradaSalida> getRegistroEntradaSalida(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RegistroEntradaSalida : {}", id);
        Optional<RegistroEntradaSalida> registroEntradaSalida = registroEntradaSalidaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(registroEntradaSalida);
    }

    /**
     * {@code DELETE  /registro-entrada-salidas/:id} : delete the "id" registroEntradaSalida.
     *
     * @param id the id of the registroEntradaSalida to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistroEntradaSalida(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RegistroEntradaSalida : {}", id);
        registroEntradaSalidaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
