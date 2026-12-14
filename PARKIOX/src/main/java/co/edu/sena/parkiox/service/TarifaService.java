package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Tarifa;
import co.edu.sena.parkiox.repository.TarifaRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Tarifa}.
 */
@Service
@Transactional
public class TarifaService {

    private static final Logger LOG = LoggerFactory.getLogger(TarifaService.class);

    private final TarifaRepository tarifaRepository;

    public TarifaService(TarifaRepository tarifaRepository) {
        this.tarifaRepository = tarifaRepository;
    }

    /**
     * Save a tarifa.
     *
     * @param tarifa the entity to save.
     * @return the persisted entity.
     */
    public Tarifa save(Tarifa tarifa) {
        LOG.debug("Request to save Tarifa : {}", tarifa);
        return tarifaRepository.save(tarifa);
    }

    /**
     * Update a tarifa.
     *
     * @param tarifa the entity to save.
     * @return the persisted entity.
     */
    public Tarifa update(Tarifa tarifa) {
        LOG.debug("Request to update Tarifa : {}", tarifa);
        return tarifaRepository.save(tarifa);
    }

    /**
     * Partially update a tarifa.
     *
     * @param tarifa the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Tarifa> partialUpdate(Tarifa tarifa) {
        LOG.debug("Request to partially update Tarifa : {}", tarifa);

        return tarifaRepository
            .findById(tarifa.getId())
            .map(existingTarifa -> {
                updateIfPresent(existingTarifa::setNombreTarifa, tarifa.getNombreTarifa());
                updateIfPresent(existingTarifa::setDescripcion, tarifa.getDescripcion());
                updateIfPresent(existingTarifa::setValor, tarifa.getValor());
                updateIfPresent(existingTarifa::setEstado, tarifa.getEstado());
                updateIfPresent(existingTarifa::setTipoVehiculo, tarifa.getTipoVehiculo());

                return existingTarifa;
            })
            .map(tarifaRepository::save);
    }

    /**
     * Get all the tarifas.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Tarifa> findAll() {
        LOG.debug("Request to get all Tarifas");
        return tarifaRepository.findAll();
    }

    /**
     * Get all the tarifas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<Tarifa> findAllWithEagerRelationships() {
        return tarifaRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one tarifa by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Tarifa> findOne(Long id) {
        LOG.debug("Request to get Tarifa : {}", id);
        return tarifaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the tarifa by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Tarifa : {}", id);
        tarifaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
