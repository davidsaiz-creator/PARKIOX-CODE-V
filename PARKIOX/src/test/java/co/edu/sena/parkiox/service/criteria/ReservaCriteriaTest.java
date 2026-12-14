package co.edu.sena.parkiox.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ReservaCriteriaTest {

    @Test
    void newReservaCriteriaHasAllFiltersNullTest() {
        var reservaCriteria = new ReservaCriteria();
        assertThat(reservaCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void reservaCriteriaFluentMethodsCreatesFiltersTest() {
        var reservaCriteria = new ReservaCriteria();

        setAllFilters(reservaCriteria);

        assertThat(reservaCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void reservaCriteriaCopyCreatesNullFilterTest() {
        var reservaCriteria = new ReservaCriteria();
        var copy = reservaCriteria.copy();

        assertThat(reservaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(reservaCriteria)
        );
    }

    @Test
    void reservaCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var reservaCriteria = new ReservaCriteria();
        setAllFilters(reservaCriteria);

        var copy = reservaCriteria.copy();

        assertThat(reservaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(reservaCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var reservaCriteria = new ReservaCriteria();

        assertThat(reservaCriteria).hasToString("ReservaCriteria{}");
    }

    private static void setAllFilters(ReservaCriteria reservaCriteria) {
        reservaCriteria.id();
        reservaCriteria.codigoReserva();
        reservaCriteria.fechaReserva();
        reservaCriteria.fechaInicio();
        reservaCriteria.fechaFin();
        reservaCriteria.valorTotal();
        reservaCriteria.estado();
        reservaCriteria.observaciones();
        reservaCriteria.fechaCancelacion();
        reservaCriteria.historialId();
        reservaCriteria.resenaId();
        reservaCriteria.pagoId();
        reservaCriteria.cuentaId();
        reservaCriteria.vehiculoId();
        reservaCriteria.espacioId();
        reservaCriteria.distinct();
    }

    private static Condition<ReservaCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCodigoReserva()) &&
                condition.apply(criteria.getFechaReserva()) &&
                condition.apply(criteria.getFechaInicio()) &&
                condition.apply(criteria.getFechaFin()) &&
                condition.apply(criteria.getValorTotal()) &&
                condition.apply(criteria.getEstado()) &&
                condition.apply(criteria.getObservaciones()) &&
                condition.apply(criteria.getFechaCancelacion()) &&
                condition.apply(criteria.getHistorialId()) &&
                condition.apply(criteria.getResenaId()) &&
                condition.apply(criteria.getPagoId()) &&
                condition.apply(criteria.getCuentaId()) &&
                condition.apply(criteria.getVehiculoId()) &&
                condition.apply(criteria.getEspacioId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ReservaCriteria> copyFiltersAre(ReservaCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCodigoReserva(), copy.getCodigoReserva()) &&
                condition.apply(criteria.getFechaReserva(), copy.getFechaReserva()) &&
                condition.apply(criteria.getFechaInicio(), copy.getFechaInicio()) &&
                condition.apply(criteria.getFechaFin(), copy.getFechaFin()) &&
                condition.apply(criteria.getValorTotal(), copy.getValorTotal()) &&
                condition.apply(criteria.getEstado(), copy.getEstado()) &&
                condition.apply(criteria.getObservaciones(), copy.getObservaciones()) &&
                condition.apply(criteria.getFechaCancelacion(), copy.getFechaCancelacion()) &&
                condition.apply(criteria.getHistorialId(), copy.getHistorialId()) &&
                condition.apply(criteria.getResenaId(), copy.getResenaId()) &&
                condition.apply(criteria.getPagoId(), copy.getPagoId()) &&
                condition.apply(criteria.getCuentaId(), copy.getCuentaId()) &&
                condition.apply(criteria.getVehiculoId(), copy.getVehiculoId()) &&
                condition.apply(criteria.getEspacioId(), copy.getEspacioId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
