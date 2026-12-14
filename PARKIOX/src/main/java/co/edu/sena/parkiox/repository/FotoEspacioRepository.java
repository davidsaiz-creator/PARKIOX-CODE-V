package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.FotoEspacio;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FotoEspacio entity.
 */
@Repository
public interface FotoEspacioRepository extends JpaRepository<FotoEspacio, Long> {
    default Optional<FotoEspacio> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FotoEspacio> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FotoEspacio> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fotoEspacio from FotoEspacio fotoEspacio left join fetch fotoEspacio.espacio",
        countQuery = "select count(fotoEspacio) from FotoEspacio fotoEspacio"
    )
    Page<FotoEspacio> findAllWithToOneRelationships(Pageable pageable);

    @Query("select fotoEspacio from FotoEspacio fotoEspacio left join fetch fotoEspacio.espacio")
    List<FotoEspacio> findAllWithToOneRelationships();

    @Query("select fotoEspacio from FotoEspacio fotoEspacio left join fetch fotoEspacio.espacio where fotoEspacio.id =:id")
    Optional<FotoEspacio> findOneWithToOneRelationships(@Param("id") Long id);
}
