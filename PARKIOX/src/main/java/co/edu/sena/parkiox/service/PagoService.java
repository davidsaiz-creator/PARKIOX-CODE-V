package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Pago;
import co.edu.sena.parkiox.repository.PagoRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Pago}.
 */
@Service
@Transactional
public class PagoService {

    private static final Logger LOG = LoggerFactory.getLogger(PagoService.class);

    private final PagoRepository pagoRepository;

    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    /**
     * Save a pago.
     *
     * @param pago the entity to save.
     * @return the persisted entity.
     */
    public Pago save(Pago pago) {
        LOG.debug("Request to save Pago : {}", pago);
        return pagoRepository.save(pago);
    }

    /**
     * Update a pago.
     *
     * @param pago the entity to save.
     * @return the persisted entity.
     */
    public Pago update(Pago pago) {
        LOG.debug("Request to update Pago : {}", pago);
        return pagoRepository.save(pago);
    }

    /**
     * Partially update a pago.
     *
     * @param pago the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Pago> partialUpdate(Pago pago) {
        LOG.debug("Request to partially update Pago : {}", pago);

        return pagoRepository
            .findById(pago.getId())
            .map(existingPago -> {
                updateIfPresent(existingPago::setMonto, pago.getMonto());
                updateIfPresent(existingPago::setMetodoPago, pago.getMetodoPago());
                updateIfPresent(existingPago::setEstadoPago, pago.getEstadoPago());
                updateIfPresent(existingPago::setReferenciaExterna, pago.getReferenciaExterna());
                updateIfPresent(existingPago::setFechaDeCreacion, pago.getFechaDeCreacion());
                updateIfPresent(existingPago::setProcesadoEn, pago.getProcesadoEn());
                updateIfPresent(existingPago::setComprobanteUrl, pago.getComprobanteUrl());

                return existingPago;
            })
            .map(pagoRepository::save);
    }

    /**
     * Get all the pagos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<Pago> findAllWithEagerRelationships(Pageable pageable) {
        return pagoRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one pago by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Pago> findOne(Long id) {
        LOG.debug("Request to get Pago : {}", id);
        return pagoRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the pago by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Pago : {}", id);
        pagoRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
