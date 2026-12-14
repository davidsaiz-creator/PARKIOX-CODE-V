package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.RegistroEntradaSalida;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RegistroEntradaSalida entity.
 */
@Repository
public interface RegistroEntradaSalidaRepository extends JpaRepository<RegistroEntradaSalida, Long> {
    default Optional<RegistroEntradaSalida> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RegistroEntradaSalida> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RegistroEntradaSalida> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select registroEntradaSalida from RegistroEntradaSalida registroEntradaSalida left join fetch registroEntradaSalida.espacio left join fetch registroEntradaSalida.tarifa left join fetch registroEntradaSalida.vehiculo",
        countQuery = "select count(registroEntradaSalida) from RegistroEntradaSalida registroEntradaSalida"
    )
    Page<RegistroEntradaSalida> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select registroEntradaSalida from RegistroEntradaSalida registroEntradaSalida left join fetch registroEntradaSalida.espacio left join fetch registroEntradaSalida.tarifa left join fetch registroEntradaSalida.vehiculo"
    )
    List<RegistroEntradaSalida> findAllWithToOneRelationships();

    @Query(
        "select registroEntradaSalida from RegistroEntradaSalida registroEntradaSalida left join fetch registroEntradaSalida.espacio left join fetch registroEntradaSalida.tarifa left join fetch registroEntradaSalida.vehiculo where registroEntradaSalida.id =:id"
    )
    Optional<RegistroEntradaSalida> findOneWithToOneRelationships(@Param("id") Long id);
}
