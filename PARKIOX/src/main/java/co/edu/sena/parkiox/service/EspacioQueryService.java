package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.*; // for static metamodels
import co.edu.sena.parkiox.domain.Espacio;
import co.edu.sena.parkiox.repository.EspacioRepository;
import co.edu.sena.parkiox.service.criteria.EspacioCriteria;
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
 * Service for executing complex queries for {@link Espacio} entities in the database.
 * The main input is a {@link EspacioCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link Espacio} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EspacioQueryService extends QueryService<Espacio> {

    private static final Logger LOG = LoggerFactory.getLogger(EspacioQueryService.class);

    private final EspacioRepository espacioRepository;

    public EspacioQueryService(EspacioRepository espacioRepository) {
        this.espacioRepository = espacioRepository;
    }

    /**
     * Return a {@link Page} of {@link Espacio} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<Espacio> findByCriteria(EspacioCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Espacio> specification = createSpecification(criteria);
        return espacioRepository.findAll(specification, page);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EspacioCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Espacio> specification = createSpecification(criteria);
        return espacioRepository.count(specification);
    }

    /**
     * Function to convert {@link EspacioCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Espacio> createSpecification(EspacioCriteria criteria) {
        Specification<Espacio> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Espacio_.sitio, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Espacio_.id),
                    buildStringSpecification(criteria.getNumero(), Espacio_.numero),
                    buildRangeSpecification(criteria.getLargo(), Espacio_.largo),
                    buildRangeSpecification(criteria.getAncho(), Espacio_.ancho),
                    buildRangeSpecification(criteria.getAlturaMaxima(), Espacio_.alturaMaxima),
                    buildSpecification(criteria.getTipoVehiculo(), Espacio_.tipoVehiculo),
                    buildSpecification(criteria.getFotoEspacioId(), root ->
                        root.join(Espacio_.fotoEspacios, JoinType.LEFT).get(FotoEspacio_.id)
                    ),
                    buildSpecification(criteria.getReservaId(), root -> root.join(Espacio_.reservas, JoinType.LEFT).get(Reserva_.id)),
                    buildSpecification(criteria.getRegistroEntradaSalidaId(), root ->
                        root.join(Espacio_.registroEntradaSalidas, JoinType.LEFT).get(RegistroEntradaSalida_.id)
                    ),
                    buildSpecification(criteria.getSitioId(), root -> root.join(Espacio_.sitio, JoinType.LEFT).get(Sitio_.id))
                )
            );
        }
        return specification;
    }
}
