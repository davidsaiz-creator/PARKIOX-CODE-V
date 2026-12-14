package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.HorarioTarifa;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the HorarioTarifa entity.
 */
@Repository
public interface HorarioTarifaRepository extends JpaRepository<HorarioTarifa, Long> {
    default Optional<HorarioTarifa> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HorarioTarifa> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HorarioTarifa> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select horarioTarifa from HorarioTarifa horarioTarifa left join fetch horarioTarifa.tarifa",
        countQuery = "select count(horarioTarifa) from HorarioTarifa horarioTarifa"
    )
    Page<HorarioTarifa> findAllWithToOneRelationships(Pageable pageable);

    @Query("select horarioTarifa from HorarioTarifa horarioTarifa left join fetch horarioTarifa.tarifa")
    List<HorarioTarifa> findAllWithToOneRelationships();

    @Query("select horarioTarifa from HorarioTarifa horarioTarifa left join fetch horarioTarifa.tarifa where horarioTarifa.id =:id")
    Optional<HorarioTarifa> findOneWithToOneRelationships(@Param("id") Long id);
}
