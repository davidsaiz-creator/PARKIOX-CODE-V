package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.RegistroEntradaSalida;
import co.edu.sena.parkiox.repository.RegistroEntradaSalidaRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.RegistroEntradaSalida}.
 */
@Service
@Transactional
public class RegistroEntradaSalidaService {

    private static final Logger LOG = LoggerFactory.getLogger(RegistroEntradaSalidaService.class);

    private final RegistroEntradaSalidaRepository registroEntradaSalidaRepository;

    public RegistroEntradaSalidaService(RegistroEntradaSalidaRepository registroEntradaSalidaRepository) {
        this.registroEntradaSalidaRepository = registroEntradaSalidaRepository;
    }

    /**
     * Save a registroEntradaSalida.
     *
     * @param registroEntradaSalida the entity to save.
     * @return the persisted entity.
     */
    public RegistroEntradaSalida save(RegistroEntradaSalida registroEntradaSalida) {
        LOG.debug("Request to save RegistroEntradaSalida : {}", registroEntradaSalida);
        return registroEntradaSalidaRepository.save(registroEntradaSalida);
    }

    /**
     * Update a registroEntradaSalida.
     *
     * @param registroEntradaSalida the entity to save.
     * @return the persisted entity.
     */
    public RegistroEntradaSalida update(RegistroEntradaSalida registroEntradaSalida) {
        LOG.debug("Request to update RegistroEntradaSalida : {}", registroEntradaSalida);
        return registroEntradaSalidaRepository.save(registroEntradaSalida);
    }

    /**
     * Partially update a registroEntradaSalida.
     *
     * @param registroEntradaSalida the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<RegistroEntradaSalida> partialUpdate(RegistroEntradaSalida registroEntradaSalida) {
        LOG.debug("Request to partially update RegistroEntradaSalida : {}", registroEntradaSalida);

        return registroEntradaSalidaRepository
            .findById(registroEntradaSalida.getId())
            .map(existingRegistroEntradaSalida -> {
                updateIfPresent(existingRegistroEntradaSalida::setFechaHoraEntrada, registroEntradaSalida.getFechaHoraEntrada());
                updateIfPresent(existingRegistroEntradaSalida::setFechaHoraSalida, registroEntradaSalida.getFechaHoraSalida());
                updateIfPresent(existingRegistroEntradaSalida::setMontoCobrado, registroEntradaSalida.getMontoCobrado());

                return existingRegistroEntradaSalida;
            })
            .map(registroEntradaSalidaRepository::save);
    }

    /**
     * Get all the registroEntradaSalidas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<RegistroEntradaSalida> findAll(Pageable pageable) {
        LOG.debug("Request to get all RegistroEntradaSalidas");
        return registroEntradaSalidaRepository.findAll(pageable);
    }

    /**
     * Get all the registroEntradaSalidas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<RegistroEntradaSalida> findAllWithEagerRelationships(Pageable pageable) {
        return registroEntradaSalidaRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one registroEntradaSalida by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<RegistroEntradaSalida> findOne(Long id) {
        LOG.debug("Request to get RegistroEntradaSalida : {}", id);
        return registroEntradaSalidaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the registroEntradaSalida by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete RegistroEntradaSalida : {}", id);
        registroEntradaSalidaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
