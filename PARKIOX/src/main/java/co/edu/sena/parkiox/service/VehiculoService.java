package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Vehiculo;
import co.edu.sena.parkiox.repository.VehiculoRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Vehiculo}.
 */
@Service
@Transactional
public class VehiculoService {

    private static final Logger LOG = LoggerFactory.getLogger(VehiculoService.class);

    private final VehiculoRepository vehiculoRepository;

    public VehiculoService(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    /**
     * Save a vehiculo.
     *
     * @param vehiculo the entity to save.
     * @return the persisted entity.
     */
    public Vehiculo save(Vehiculo vehiculo) {
        LOG.debug("Request to save Vehiculo : {}", vehiculo);
        return vehiculoRepository.save(vehiculo);
    }

    /**
     * Update a vehiculo.
     *
     * @param vehiculo the entity to save.
     * @return the persisted entity.
     */
    public Vehiculo update(Vehiculo vehiculo) {
        LOG.debug("Request to update Vehiculo : {}", vehiculo);
        return vehiculoRepository.save(vehiculo);
    }

    /**
     * Partially update a vehiculo.
     *
     * @param vehiculo the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Vehiculo> partialUpdate(Vehiculo vehiculo) {
        LOG.debug("Request to partially update Vehiculo : {}", vehiculo);

        return vehiculoRepository
            .findById(vehiculo.getId())
            .map(existingVehiculo -> {
                updateIfPresent(existingVehiculo::setPlaca, vehiculo.getPlaca());
                updateIfPresent(existingVehiculo::setMarca, vehiculo.getMarca());
                updateIfPresent(existingVehiculo::setModelo, vehiculo.getModelo());
                updateIfPresent(existingVehiculo::setTipoVehiculo, vehiculo.getTipoVehiculo());

                return existingVehiculo;
            })
            .map(vehiculoRepository::save);
    }

    /**
     * Get all the vehiculos.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Vehiculo> findAll() {
        LOG.debug("Request to get all Vehiculos");
        return vehiculoRepository.findAll();
    }

    /**
     * Get one vehiculo by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Vehiculo> findOne(Long id) {
        LOG.debug("Request to get Vehiculo : {}", id);
        return vehiculoRepository.findById(id);
    }

    /**
     * Delete the vehiculo by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Vehiculo : {}", id);
        vehiculoRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
