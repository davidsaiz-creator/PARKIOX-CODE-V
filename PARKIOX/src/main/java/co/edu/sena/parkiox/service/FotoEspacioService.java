package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.FotoEspacio;
import co.edu.sena.parkiox.repository.FotoEspacioRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.FotoEspacio}.
 */
@Service
@Transactional
public class FotoEspacioService {

    private static final Logger LOG = LoggerFactory.getLogger(FotoEspacioService.class);

    private final FotoEspacioRepository fotoEspacioRepository;

    public FotoEspacioService(FotoEspacioRepository fotoEspacioRepository) {
        this.fotoEspacioRepository = fotoEspacioRepository;
    }

    /**
     * Save a fotoEspacio.
     *
     * @param fotoEspacio the entity to save.
     * @return the persisted entity.
     */
    public FotoEspacio save(FotoEspacio fotoEspacio) {
        LOG.debug("Request to save FotoEspacio : {}", fotoEspacio);
        return fotoEspacioRepository.save(fotoEspacio);
    }

    /**
     * Update a fotoEspacio.
     *
     * @param fotoEspacio the entity to save.
     * @return the persisted entity.
     */
    public FotoEspacio update(FotoEspacio fotoEspacio) {
        LOG.debug("Request to update FotoEspacio : {}", fotoEspacio);
        return fotoEspacioRepository.save(fotoEspacio);
    }

    /**
     * Partially update a fotoEspacio.
     *
     * @param fotoEspacio the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<FotoEspacio> partialUpdate(FotoEspacio fotoEspacio) {
        LOG.debug("Request to partially update FotoEspacio : {}", fotoEspacio);

        return fotoEspacioRepository
            .findById(fotoEspacio.getId())
            .map(existingFotoEspacio -> {
                updateIfPresent(existingFotoEspacio::setUrlFoto, fotoEspacio.getUrlFoto());
                updateIfPresent(existingFotoEspacio::setFechaSubida, fotoEspacio.getFechaSubida());

                return existingFotoEspacio;
            })
            .map(fotoEspacioRepository::save);
    }

    /**
     * Get all the fotoEspacios.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FotoEspacio> findAll() {
        LOG.debug("Request to get all FotoEspacios");
        return fotoEspacioRepository.findAll();
    }

    /**
     * Get all the fotoEspacios with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<FotoEspacio> findAllWithEagerRelationships() {
        return fotoEspacioRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one fotoEspacio by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<FotoEspacio> findOne(Long id) {
        LOG.debug("Request to get FotoEspacio : {}", id);
        return fotoEspacioRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the fotoEspacio by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete FotoEspacio : {}", id);
        fotoEspacioRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
