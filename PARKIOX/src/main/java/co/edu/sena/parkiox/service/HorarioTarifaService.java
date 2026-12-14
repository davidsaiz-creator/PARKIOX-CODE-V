package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.HorarioTarifa;
import co.edu.sena.parkiox.repository.HorarioTarifaRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.HorarioTarifa}.
 */
@Service
@Transactional
public class HorarioTarifaService {

    private static final Logger LOG = LoggerFactory.getLogger(HorarioTarifaService.class);

    private final HorarioTarifaRepository horarioTarifaRepository;

    public HorarioTarifaService(HorarioTarifaRepository horarioTarifaRepository) {
        this.horarioTarifaRepository = horarioTarifaRepository;
    }

    /**
     * Save a horarioTarifa.
     *
     * @param horarioTarifa the entity to save.
     * @return the persisted entity.
     */
    public HorarioTarifa save(HorarioTarifa horarioTarifa) {
        LOG.debug("Request to save HorarioTarifa : {}", horarioTarifa);
        return horarioTarifaRepository.save(horarioTarifa);
    }

    /**
     * Update a horarioTarifa.
     *
     * @param horarioTarifa the entity to save.
     * @return the persisted entity.
     */
    public HorarioTarifa update(HorarioTarifa horarioTarifa) {
        LOG.debug("Request to update HorarioTarifa : {}", horarioTarifa);
        return horarioTarifaRepository.save(horarioTarifa);
    }

    /**
     * Partially update a horarioTarifa.
     *
     * @param horarioTarifa the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<HorarioTarifa> partialUpdate(HorarioTarifa horarioTarifa) {
        LOG.debug("Request to partially update HorarioTarifa : {}", horarioTarifa);

        return horarioTarifaRepository
            .findById(horarioTarifa.getId())
            .map(existingHorarioTarifa -> {
                updateIfPresent(existingHorarioTarifa::setDiaSemana, horarioTarifa.getDiaSemana());
                updateIfPresent(existingHorarioTarifa::setHoraInicio, horarioTarifa.getHoraInicio());
                updateIfPresent(existingHorarioTarifa::setHoraFin, horarioTarifa.getHoraFin());

                return existingHorarioTarifa;
            })
            .map(horarioTarifaRepository::save);
    }

    /**
     * Get all the horarioTarifas.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<HorarioTarifa> findAll() {
        LOG.debug("Request to get all HorarioTarifas");
        return horarioTarifaRepository.findAll();
    }

    /**
     * Get all the horarioTarifas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<HorarioTarifa> findAllWithEagerRelationships() {
        return horarioTarifaRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one horarioTarifa by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<HorarioTarifa> findOne(Long id) {
        LOG.debug("Request to get HorarioTarifa : {}", id);
        return horarioTarifaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the horarioTarifa by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete HorarioTarifa : {}", id);
        horarioTarifaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
