package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.Historial;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Historial entity.
 */
@Repository
public interface HistorialRepository extends JpaRepository<Historial, Long> {
    default Optional<Historial> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Historial> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Historial> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select historial from Historial historial left join fetch historial.reserva left join fetch historial.usuario",
        countQuery = "select count(historial) from Historial historial"
    )
    Page<Historial> findAllWithToOneRelationships(Pageable pageable);

    @Query("select historial from Historial historial left join fetch historial.reserva left join fetch historial.usuario")
    List<Historial> findAllWithToOneRelationships();

    @Query(
        "select historial from Historial historial left join fetch historial.reserva left join fetch historial.usuario where historial.id =:id"
    )
    Optional<Historial> findOneWithToOneRelationships(@Param("id") Long id);
}
