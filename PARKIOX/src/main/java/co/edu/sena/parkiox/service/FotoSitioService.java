package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.FotoSitio;
import co.edu.sena.parkiox.repository.FotoSitioRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.FotoSitio}.
 */
@Service
@Transactional
public class FotoSitioService {

    private static final Logger LOG = LoggerFactory.getLogger(FotoSitioService.class);

    private final FotoSitioRepository fotoSitioRepository;

    public FotoSitioService(FotoSitioRepository fotoSitioRepository) {
        this.fotoSitioRepository = fotoSitioRepository;
    }

    /**
     * Save a fotoSitio.
     *
     * @param fotoSitio the entity to save.
     * @return the persisted entity.
     */
    public FotoSitio save(FotoSitio fotoSitio) {
        LOG.debug("Request to save FotoSitio : {}", fotoSitio);
        return fotoSitioRepository.save(fotoSitio);
    }

    /**
     * Update a fotoSitio.
     *
     * @param fotoSitio the entity to save.
     * @return the persisted entity.
     */
    public FotoSitio update(FotoSitio fotoSitio) {
        LOG.debug("Request to update FotoSitio : {}", fotoSitio);
        return fotoSitioRepository.save(fotoSitio);
    }

    /**
     * Partially update a fotoSitio.
     *
     * @param fotoSitio the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<FotoSitio> partialUpdate(FotoSitio fotoSitio) {
        LOG.debug("Request to partially update FotoSitio : {}", fotoSitio);

        return fotoSitioRepository
            .findById(fotoSitio.getId())
            .map(existingFotoSitio -> {
                updateIfPresent(existingFotoSitio::setUrlFoto, fotoSitio.getUrlFoto());
                updateIfPresent(existingFotoSitio::setFechaSubida, fotoSitio.getFechaSubida());

                return existingFotoSitio;
            })
            .map(fotoSitioRepository::save);
    }

    /**
     * Get all the fotoSitios.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FotoSitio> findAll() {
        LOG.debug("Request to get all FotoSitios");
        return fotoSitioRepository.findAll();
    }

    /**
     * Get all the fotoSitios with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<FotoSitio> findAllWithEagerRelationships() {
        return fotoSitioRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one fotoSitio by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<FotoSitio> findOne(Long id) {
        LOG.debug("Request to get FotoSitio : {}", id);
        return fotoSitioRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the fotoSitio by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete FotoSitio : {}", id);
        fotoSitioRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
