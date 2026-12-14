package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.CuentaVehiculo;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CuentaVehiculo entity.
 */
@Repository
public interface CuentaVehiculoRepository extends JpaRepository<CuentaVehiculo, Long> {
    default Optional<CuentaVehiculo> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CuentaVehiculo> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CuentaVehiculo> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select cuentaVehiculo from CuentaVehiculo cuentaVehiculo left join fetch cuentaVehiculo.cuenta left join fetch cuentaVehiculo.vehiculo",
        countQuery = "select count(cuentaVehiculo) from CuentaVehiculo cuentaVehiculo"
    )
    Page<CuentaVehiculo> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select cuentaVehiculo from CuentaVehiculo cuentaVehiculo left join fetch cuentaVehiculo.cuenta left join fetch cuentaVehiculo.vehiculo"
    )
    List<CuentaVehiculo> findAllWithToOneRelationships();

    @Query(
        "select cuentaVehiculo from CuentaVehiculo cuentaVehiculo left join fetch cuentaVehiculo.cuenta left join fetch cuentaVehiculo.vehiculo where cuentaVehiculo.id =:id"
    )
    Optional<CuentaVehiculo> findOneWithToOneRelationships(@Param("id") Long id);
}
