package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Cuenta;
import co.edu.sena.parkiox.repository.CuentaRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Cuenta}.
 */
@Service
@Transactional
public class CuentaService {

    private static final Logger LOG = LoggerFactory.getLogger(CuentaService.class);

    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    /**
     * Save a cuenta.
     *
     * @param cuenta the entity to save.
     * @return the persisted entity.
     */
    public Cuenta save(Cuenta cuenta) {
        LOG.debug("Request to save Cuenta : {}", cuenta);
        return cuentaRepository.save(cuenta);
    }

    /**
     * Update a cuenta.
     *
     * @param cuenta the entity to save.
     * @return the persisted entity.
     */
    public Cuenta update(Cuenta cuenta) {
        LOG.debug("Request to update Cuenta : {}", cuenta);
        return cuentaRepository.save(cuenta);
    }

    /**
     * Partially update a cuenta.
     *
     * @param cuenta the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Cuenta> partialUpdate(Cuenta cuenta) {
        LOG.debug("Request to partially update Cuenta : {}", cuenta);

        return cuentaRepository
            .findById(cuenta.getId())
            .map(existingCuenta -> {
                updateIfPresent(existingCuenta::setTipoDocumento, cuenta.getTipoDocumento());
                updateIfPresent(existingCuenta::setNumeroDocumento, cuenta.getNumeroDocumento());
                updateIfPresent(existingCuenta::setPrimerNombre, cuenta.getPrimerNombre());
                updateIfPresent(existingCuenta::setSegundoNombre, cuenta.getSegundoNombre());
                updateIfPresent(existingCuenta::setPrimerApellido, cuenta.getPrimerApellido());
                updateIfPresent(existingCuenta::setSegundoApellido, cuenta.getSegundoApellido());
                updateIfPresent(existingCuenta::setTelefono, cuenta.getTelefono());
                updateIfPresent(existingCuenta::setImagenPerfil, cuenta.getImagenPerfil());

                return existingCuenta;
            })
            .map(cuentaRepository::save);
    }

    /**
     * Get all the cuentas.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Cuenta> findAll() {
        LOG.debug("Request to get all Cuentas");
        return cuentaRepository.findAll();
    }

    /**
     * Get all the cuentas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<Cuenta> findAllWithEagerRelationships() {
        return cuentaRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one cuenta by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Cuenta> findOne(Long id) {
        LOG.debug("Request to get Cuenta : {}", id);
        return cuentaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the cuenta by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Cuenta : {}", id);
        cuentaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
