package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.Favorito;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Favorito entity.
 */
@Repository
public interface FavoritoRepository extends JpaRepository<Favorito, Long> {
    default Optional<Favorito> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Favorito> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Favorito> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select favorito from Favorito favorito left join fetch favorito.sitio left join fetch favorito.usuario",
        countQuery = "select count(favorito) from Favorito favorito"
    )
    Page<Favorito> findAllWithToOneRelationships(Pageable pageable);

    @Query("select favorito from Favorito favorito left join fetch favorito.sitio left join fetch favorito.usuario")
    List<Favorito> findAllWithToOneRelationships();

    @Query("select favorito from Favorito favorito left join fetch favorito.sitio left join fetch favorito.usuario where favorito.id =:id")
    Optional<Favorito> findOneWithToOneRelationships(@Param("id") Long id);
}
