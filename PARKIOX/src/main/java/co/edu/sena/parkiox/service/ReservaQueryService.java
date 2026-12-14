package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.*; // for static metamodels
import co.edu.sena.parkiox.domain.Reserva;
import co.edu.sena.parkiox.repository.ReservaRepository;
import co.edu.sena.parkiox.service.criteria.ReservaCriteria;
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
 * Service for executing complex queries for {@link Reserva} entities in the database.
 * The main input is a {@link ReservaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link Reserva} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ReservaQueryService extends QueryService<Reserva> {

    private static final Logger LOG = LoggerFactory.getLogger(ReservaQueryService.class);

    private final ReservaRepository reservaRepository;

    public ReservaQueryService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    /**
     * Return a {@link Page} of {@link Reserva} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<Reserva> findByCriteria(ReservaCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Reserva> specification = createSpecification(criteria);
        return reservaRepository.findAll(specification, page);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ReservaCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Reserva> specification = createSpecification(criteria);
        return reservaRepository.count(specification);
    }

    /**
     * Function to convert {@link ReservaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Reserva> createSpecification(ReservaCriteria criteria) {
        Specification<Reserva> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Reserva_.cuenta, JoinType.LEFT);
                root.fetch(Reserva_.vehiculo, JoinType.LEFT);
                root.fetch(Reserva_.espacio, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Reserva_.id),
                    buildStringSpecification(criteria.getCodigoReserva(), Reserva_.codigoReserva),
                    buildRangeSpecification(criteria.getFechaReserva(), Reserva_.fechaReserva),
                    buildRangeSpecification(criteria.getFechaInicio(), Reserva_.fechaInicio),
                    buildRangeSpecification(criteria.getFechaFin(), Reserva_.fechaFin),
                    buildRangeSpecification(criteria.getValorTotal(), Reserva_.valorTotal),
                    buildSpecification(criteria.getEstado(), Reserva_.estado),
                    buildStringSpecification(criteria.getObservaciones(), Reserva_.observaciones),
                    buildRangeSpecification(criteria.getFechaCancelacion(), Reserva_.fechaCancelacion),
                    buildSpecification(criteria.getHistorialId(), root -> root.join(Reserva_.historials, JoinType.LEFT).get(Historial_.id)),
                    buildSpecification(criteria.getResenaId(), root -> root.join(Reserva_.resenas, JoinType.LEFT).get(Resena_.id)),
                    buildSpecification(criteria.getPagoId(), root -> root.join(Reserva_.pagos, JoinType.LEFT).get(Pago_.id)),
                    buildSpecification(criteria.getCuentaId(), root -> root.join(Reserva_.cuenta, JoinType.LEFT).get(Cuenta_.id)),
                    buildSpecification(criteria.getVehiculoId(), root -> root.join(Reserva_.vehiculo, JoinType.LEFT).get(Vehiculo_.id)),
                    buildSpecification(criteria.getEspacioId(), root -> root.join(Reserva_.espacio, JoinType.LEFT).get(Espacio_.id))
                )
            );
        }
        return specification;
    }
}
