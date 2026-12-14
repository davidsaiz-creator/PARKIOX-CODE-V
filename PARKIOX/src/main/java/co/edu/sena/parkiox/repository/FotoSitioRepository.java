package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.FotoSitio;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FotoSitio entity.
 */
@Repository
public interface FotoSitioRepository extends JpaRepository<FotoSitio, Long> {
    default Optional<FotoSitio> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FotoSitio> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FotoSitio> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fotoSitio from FotoSitio fotoSitio left join fetch fotoSitio.sitio",
        countQuery = "select count(fotoSitio) from FotoSitio fotoSitio"
    )
    Page<FotoSitio> findAllWithToOneRelationships(Pageable pageable);

    @Query("select fotoSitio from FotoSitio fotoSitio left join fetch fotoSitio.sitio")
    List<FotoSitio> findAllWithToOneRelationships();

    @Query("select fotoSitio from FotoSitio fotoSitio left join fetch fotoSitio.sitio where fotoSitio.id =:id")
    Optional<FotoSitio> findOneWithToOneRelationships(@Param("id") Long id);
}
