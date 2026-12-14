package co.edu.sena.parkiox.repository;

import co.edu.sena.parkiox.domain.Sitio;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Sitio entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SitioRepository extends JpaRepository<Sitio, Long>, JpaSpecificationExecutor<Sitio> {}
