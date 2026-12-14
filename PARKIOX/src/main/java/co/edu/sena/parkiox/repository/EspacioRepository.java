package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.Espacio;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Espacio entity.
 */
@Repository
public interface EspacioRepository extends JpaRepository<Espacio, Long>, JpaSpecificationExecutor<Espacio> {
    default Optional<Espacio> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Espacio> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Espacio> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select espacio from Espacio espacio left join fetch espacio.sitio",
        countQuery = "select count(espacio) from Espacio espacio"
    )
    Page<Espacio> findAllWithToOneRelationships(Pageable pageable);

    @Query("select espacio from Espacio espacio left join fetch espacio.sitio")
    List<Espacio> findAllWithToOneRelationships();

    @Query("select espacio from Espacio espacio left join fetch espacio.sitio where espacio.id =:id")
    Optional<Espacio> findOneWithToOneRelationships(@Param("id") Long id);
}
