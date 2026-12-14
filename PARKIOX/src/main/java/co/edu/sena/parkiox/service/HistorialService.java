package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Historial;
import co.edu.sena.parkiox.repository.HistorialRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Historial}.
 */
@Service
@Transactional
public class HistorialService {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialService.class);

    private final HistorialRepository historialRepository;

    public HistorialService(HistorialRepository historialRepository) {
        this.historialRepository = historialRepository;
    }

    /**
     * Save a historial.
     *
     * @param historial the entity to save.
     * @return the persisted entity.
     */
    public Historial save(Historial historial) {
        LOG.debug("Request to save Historial : {}", historial);
        return historialRepository.save(historial);
    }

    /**
     * Update a historial.
     *
     * @param historial the entity to save.
     * @return the persisted entity.
     */
    public Historial update(Historial historial) {
        LOG.debug("Request to update Historial : {}", historial);
        return historialRepository.save(historial);
    }

    /**
     * Partially update a historial.
     *
     * @param historial the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Historial> partialUpdate(Historial historial) {
        LOG.debug("Request to partially update Historial : {}", historial);

        return historialRepository
            .findById(historial.getId())
            .map(existingHistorial -> {
                updateIfPresent(existingHistorial::setCreadoEn, historial.getCreadoEn());
                updateIfPresent(existingHistorial::setEntradaReal, historial.getEntradaReal());
                updateIfPresent(existingHistorial::setSalidaReal, historial.getSalidaReal());
                updateIfPresent(existingHistorial::setMetodoAcceso, historial.getMetodoAcceso());
                updateIfPresent(existingHistorial::setObservaciones, historial.getObservaciones());

                return existingHistorial;
            })
            .map(historialRepository::save);
    }

    /**
     * Get all the historials.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<Historial> findAll(Pageable pageable) {
        LOG.debug("Request to get all Historials");
        return historialRepository.findAll(pageable);
    }

    /**
     * Get all the historials with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<Historial> findAllWithEagerRelationships(Pageable pageable) {
        return historialRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one historial by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Historial> findOne(Long id) {
        LOG.debug("Request to get Historial : {}", id);
        return historialRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the historial by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Historial : {}", id);
        historialRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
