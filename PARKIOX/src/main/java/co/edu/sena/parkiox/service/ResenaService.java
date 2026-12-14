package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Resena;
import co.edu.sena.parkiox.repository.ResenaRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Resena}.
 */
@Service
@Transactional
public class ResenaService {

    private static final Logger LOG = LoggerFactory.getLogger(ResenaService.class);

    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    /**
     * Save a resena.
     *
     * @param resena the entity to save.
     * @return the persisted entity.
     */
    public Resena save(Resena resena) {
        LOG.debug("Request to save Resena : {}", resena);
        return resenaRepository.save(resena);
    }

    /**
     * Update a resena.
     *
     * @param resena the entity to save.
     * @return the persisted entity.
     */
    public Resena update(Resena resena) {
        LOG.debug("Request to update Resena : {}", resena);
        return resenaRepository.save(resena);
    }

    /**
     * Partially update a resena.
     *
     * @param resena the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Resena> partialUpdate(Resena resena) {
        LOG.debug("Request to partially update Resena : {}", resena);

        return resenaRepository
            .findById(resena.getId())
            .map(existingResena -> {
                updateIfPresent(existingResena::setCalificacion, resena.getCalificacion());
                updateIfPresent(existingResena::setComentario, resena.getComentario());
                updateIfPresent(existingResena::setCreadoEn, resena.getCreadoEn());

                return existingResena;
            })
            .map(resenaRepository::save);
    }

    /**
     * Get all the resenas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<Resena> findAll(Pageable pageable) {
        LOG.debug("Request to get all Resenas");
        return resenaRepository.findAll(pageable);
    }

    /**
     * Get all the resenas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<Resena> findAllWithEagerRelationships(Pageable pageable) {
        return resenaRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     * Get one resena by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Resena> findOne(Long id) {
        LOG.debug("Request to get Resena : {}", id);
        return resenaRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the resena by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Resena : {}", id);
        resenaRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
