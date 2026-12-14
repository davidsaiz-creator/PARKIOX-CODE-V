package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.*; // for static metamodels
import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.SitioRepository;
import co.edu.sena.parkiox.service.criteria.SitioCriteria;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Sitio} entities in the database.
 * The main input is a {@link SitioCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link Sitio} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SitioQueryService extends QueryService<Sitio> {

    private static final Logger LOG = LoggerFactory.getLogger(SitioQueryService.class);

    private final SitioRepository sitioRepository;

    public SitioQueryService(SitioRepository sitioRepository) {
        this.sitioRepository = sitioRepository;
    }

    /**
     * Return a {@link Page} of {@link Sitio} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<Sitio> findByCriteria(SitioCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Sitio> specification = createSpecification(criteria);
        return sitioRepository.findAll(specification, page);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SitioCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Sitio> specification = createSpecification(criteria);
        return sitioRepository.count(specification);
    }

    /**
     * Function to convert {@link SitioCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Sitio> createSpecification(SitioCriteria criteria) {
        Specification<Sitio> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Sitio_.id),
                    buildStringSpecification(criteria.getNombre(), Sitio_.nombre),
                    buildStringSpecification(criteria.getDireccion(), Sitio_.direccion),
                    buildStringSpecification(criteria.getTelefono(), Sitio_.telefono),
                    buildRangeSpecification(criteria.getHorarioApertura(), Sitio_.horarioApertura),
                    buildRangeSpecification(criteria.getHorarioCierre(), Sitio_.horarioCierre),
                    buildStringSpecification(criteria.getDescripcion(), Sitio_.descripcion),
                    buildStringSpecification(criteria.getUrlCertificadoCtl(), Sitio_.urlCertificadoCtl),
                    buildSpecification(criteria.getFotoSitioId(), root -> root.join(Sitio_.fotoSitios, JoinType.LEFT).get(FotoSitio_.id)),
                    buildSpecification(criteria.getEspacioId(), root -> root.join(Sitio_.espacios, JoinType.LEFT).get(Espacio_.id)),
                    buildSpecification(criteria.getTarifaId(), root -> root.join(Sitio_.tarifas, JoinType.LEFT).get(Tarifa_.id)),
                    buildSpecification(criteria.getFavoritoId(), root -> root.join(Sitio_.favoritos, JoinType.LEFT).get(Favorito_.id)),
                    buildSpecification(criteria.getResenaId(), root -> root.join(Sitio_.resenas, JoinType.LEFT).get(Resena_.id))
                )
            );
        }
        return specification;
    }
}
