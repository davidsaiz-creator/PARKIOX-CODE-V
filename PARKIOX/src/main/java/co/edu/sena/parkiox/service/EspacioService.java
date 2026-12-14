package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.repository.EspacioRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Espacio}.
 */
@Service
@Transactional
public class EspacioService {

    private static final Logger LOG = LoggerFactory.getLogger(EspacioService.class);

    private final EspacioRepository espacioRepository;

    public EspacioService(EspacioRepository espacioRepository) {
        this.espacioRepository = espacioRepository;
    }

    /**
     * Save a espacio.
     *
     * @param espacio the entity to save.
     * @return the persisted entity.
     */
    public Espacio save(Espacio espacio) {
        LOG.debug("Request to save Espacio : {}", espacio);
        return espacioRepository.save(espacio);
    }

    /**
     * Update a espacio.
     *
     * @param espacio the entity to save.
     * @return the persisted entity.
     */
    public Espacio update(Espacio espacio) {
        LOG.debug("Request to update Espacio : {}", espacio);
        return espacioRepository.save(espacio);
    }

    /**
     * Partially update a espacio.
     *
     * @param espacio the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Espacio> partialUpdate(Espacio espacio) {
        LOG.debug("Request to partially update Espacio : {}", espacio);

        return espacioRepository
            .findById(espacio.getId())
            .map(existingEspacio -> {
                updateIfPresent(existingEspacio::setNumero, espacio.getNumero());
                updateIfPresent(existingEspacio::setLargo, espacio.getLargo());
                updateIfPresent(existingEspacio::setAncho, espacio.getAncho());
                updateIfPresent(existingEspacio::setAlturaMaxima, espacio.getAlturaMaxima());
                updateIfPresent(existingEspacio::setTipoVehiculo, espacio.getTipoVehiculo());

                return existingEspacio;
            })
            .map(espacioRepository::save);
    }

    /**
     * Get all the espacios with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<Espacio> findAllWithEagerRelationships(Pageable pageable) {
        return espacioRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one espacio by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Espacio> findOne(Long id) {
        LOG.debug("Request to get Espacio : {}", id);
        return espacioRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the espacio by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Espacio : {}", id);
        espacioRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
