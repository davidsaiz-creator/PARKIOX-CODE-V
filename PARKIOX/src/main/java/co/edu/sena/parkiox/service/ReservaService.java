package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.repository.ReservaRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Reserva}.
 */
@Service
@Transactional
public class ReservaService {

    private static final Logger LOG = LoggerFactory.getLogger(ReservaService.class);

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    /**
     * Save a reserva.
     *
     * @param reserva the entity to save.
     * @return the persisted entity.
     */
    public Reserva save(Reserva reserva) {
        LOG.debug("Request to save Reserva : {}", reserva);
        return reservaRepository.save(reserva);
    }

    /**
     * Update a reserva.
     *
     * @param reserva the entity to save.
     * @return the persisted entity.
     */
    public Reserva update(Reserva reserva) {
        LOG.debug("Request to update Reserva : {}", reserva);
        return reservaRepository.save(reserva);
    }

    /**
     * Partially update a reserva.
     *
     * @param reserva the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Reserva> partialUpdate(Reserva reserva) {
        LOG.debug("Request to partially update Reserva : {}", reserva);

        return reservaRepository
            .findById(reserva.getId())
            .map(existingReserva -> {
                updateIfPresent(existingReserva::setCodigoReserva, reserva.getCodigoReserva());
                updateIfPresent(existingReserva::setFechaReserva, reserva.getFechaReserva());
                updateIfPresent(existingReserva::setFechaInicio, reserva.getFechaInicio());
                updateIfPresent(existingReserva::setFechaFin, reserva.getFechaFin());
                updateIfPresent(existingReserva::setValorTotal, reserva.getValorTotal());
                updateIfPresent(existingReserva::setEstado, reserva.getEstado());
                updateIfPresent(existingReserva::setObservaciones, reserva.getObservaciones());
                updateIfPresent(existingReserva::setFechaCancelacion, reserva.getFechaCancelacion());

                return existingReserva;
            })
            .map(reservaRepository::save);
    }

    /**
     * Get all the reservas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<Reserva> findAllWithEagerRelationships(Pageable pageable) {
        return reservaRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one reserva by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Reserva> findOne(Long id) {
        LOG.debug("Request to get Reserva : {}", id);
        return reservaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the reserva by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Reserva : {}", id);
        reservaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
