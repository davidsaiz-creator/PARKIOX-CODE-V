package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Favorito;
import co.edu.sena.parkiox.repository.FavoritoRepository;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Favorito}.
 */
@Service
@Transactional
public class FavoritoService {

    private static final Logger LOG = LoggerFactory.getLogger(FavoritoService.class);

    private final FavoritoRepository favoritoRepository;

    public FavoritoService(FavoritoRepository favoritoRepository) {
        this.favoritoRepository = favoritoRepository;
    }

    /**
     * Save a favorito.
     *
     * @param favorito the entity to save.
     * @return the persisted entity.
     */
    public Favorito save(Favorito favorito) {
        LOG.debug("Request to save Favorito : {}", favorito);
        return favoritoRepository.save(favorito);
    }

    /**
     * Update a favorito.
     *
     * @param favorito the entity to save.
     * @return the persisted entity.
     */
    public Favorito update(Favorito favorito) {
        LOG.debug("Request to update Favorito : {}", favorito);
        return favoritoRepository.save(favorito);
    }

    /**
     * Partially update a favorito.
     *
     * @param favorito the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Favorito> partialUpdate(Favorito favorito) {
        LOG.debug("Request to partially update Favorito : {}", favorito);

        return favoritoRepository
            .findById(favorito.getId())
            .map(existingFavorito -> {
                updateIfPresent(existingFavorito::setGuardadoEn, favorito.getGuardadoEn());

                return existingFavorito;
            })
            .map(favoritoRepository::save);
    }

    /**
     * Get all the favoritos.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Favorito> findAll() {
        LOG.debug("Request to get all Favoritos");
        return favoritoRepository.findAll();
    }

    /**
     * Get all the favoritos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<Favorito> findAllWithEagerRelationships() {
        return favoritoRepository.findAllWithEagerRelationships();
    }

    /**
     * Get one favorito by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Favorito> findOne(Long id) {
        LOG.debug("Request to get Favorito : {}", id);
        return favoritoRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the favorito by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Favorito : {}", id);
        favoritoRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
