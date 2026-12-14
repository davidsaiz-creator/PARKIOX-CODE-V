package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.Tarifa;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Tarifa entity.
 */
@Repository
public interface TarifaRepository extends JpaRepository<Tarifa, Long> {
    default Optional<Tarifa> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Tarifa> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Tarifa> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(value = "select tarifa from Tarifa tarifa left join fetch tarifa.sitio", countQuery = "select count(tarifa) from Tarifa tarifa")
    Page<Tarifa> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tarifa from Tarifa tarifa left join fetch tarifa.sitio")
    List<Tarifa> findAllWithToOneRelationships();

    @Query("select tarifa from Tarifa tarifa left join fetch tarifa.sitio where tarifa.id =:id")
    Optional<Tarifa> findOneWithToOneRelationships(@Param("id") Long id);
}
