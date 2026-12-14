package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.CuentaVehiculo;
import co.edu.sena.parkiox.repository.CuentaVehiculoRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.CuentaVehiculo}.
 */
@Service
@Transactional
public class CuentaVehiculoService {

    private static final Logger LOG = LoggerFactory.getLogger(CuentaVehiculoService.class);

    private final CuentaVehiculoRepository cuentaVehiculoRepository;

    public CuentaVehiculoService(CuentaVehiculoRepository cuentaVehiculoRepository) {
        this.cuentaVehiculoRepository = cuentaVehiculoRepository;
    }

    /**
     * Save a cuentaVehiculo.
     *
     * @param cuentaVehiculo the entity to save.
     * @return the persisted entity.
     */
    public CuentaVehiculo save(CuentaVehiculo cuentaVehiculo) {
        LOG.debug("Request to save CuentaVehiculo : {}", cuentaVehiculo);
        return cuentaVehiculoRepository.save(cuentaVehiculo);
    }

    /**
     * Update a cuentaVehiculo.
     *
     * @param cuentaVehiculo the entity to save.
     * @return the persisted entity.
     */
    public CuentaVehiculo update(CuentaVehiculo cuentaVehiculo) {
        LOG.debug("Request to update CuentaVehiculo : {}", cuentaVehiculo);
        return cuentaVehiculoRepository.save(cuentaVehiculo);
    }

    /**
     * Partially update a cuentaVehiculo.
     *
     * @param cuentaVehiculo the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CuentaVehiculo> partialUpdate(CuentaVehiculo cuentaVehiculo) {
        LOG.debug("Request to partially update CuentaVehiculo : {}", cuentaVehiculo);

        return cuentaVehiculoRepository
            .findById(cuentaVehiculo.getId())
            .map(existingCuentaVehiculo -> {
                updateIfPresent(existingCuentaVehiculo::setColor, cuentaVehiculo.getColor());
                updateIfPresent(existingCuentaVehiculo::setUrlTarjetaPropiedad, cuentaVehiculo.getUrlTarjetaPropiedad());
                updateIfPresent(existingCuentaVehiculo::setUrlFoto, cuentaVehiculo.getUrlFoto());
                updateIfPresent(existingCuentaVehiculo::setFechaRegistro, cuentaVehiculo.getFechaRegistro());

                return existingCuentaVehiculo;
            })
            .map(cuentaVehiculoRepository::save);
    }

    /**
     * Get all the cuentaVehiculos.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<CuentaVehiculo> findAll() {
        LOG.debug("Request to get all CuentaVehiculos");
        return cuentaVehiculoRepository.findAll();
    }

    /**
     * Get all the cuentaVehiculos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<CuentaVehiculo> findAllWithEagerRelationships() {
        return cuentaVehiculoRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one cuentaVehiculo by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CuentaVehiculo> findOne(Long id) {
        LOG.debug("Request to get CuentaVehiculo : {}", id);
        return cuentaVehiculoRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the cuentaVehiculo by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete CuentaVehiculo : {}", id);
        cuentaVehiculoRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
