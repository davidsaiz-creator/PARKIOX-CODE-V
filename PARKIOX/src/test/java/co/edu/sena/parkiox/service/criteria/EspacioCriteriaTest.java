package co.edu.sena.parkiox.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EspacioCriteriaTest {

    @Test
    void newEspacioCriteriaHasAllFiltersNullTest() {
        var espacioCriteria = new EspacioCriteria();
        assertThat(espacioCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void espacioCriteriaFluentMethodsCreatesFiltersTest() {
        var espacioCriteria = new EspacioCriteria();

        setAllFilters(espacioCriteria);

        assertThat(espacioCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void espacioCriteriaCopyCreatesNullFilterTest() {
        var espacioCriteria = new EspacioCriteria();
        var copy = espacioCriteria.copy();

        assertThat(espacioCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(espacioCriteria)
        );
    }

    @Test
    void espacioCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var espacioCriteria = new EspacioCriteria();
        setAllFilters(espacioCriteria);

        var copy = espacioCriteria.copy();

        assertThat(espacioCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(espacioCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var espacioCriteria = new EspacioCriteria();

        assertThat(espacioCriteria).hasToString("EspacioCriteria{}");
    }

    private static void setAllFilters(EspacioCriteria espacioCriteria) {
        espacioCriteria.id();
        espacioCriteria.numero();
        espacioCriteria.largo();
        espacioCriteria.ancho();
        espacioCriteria.alturaMaxima();
        espacioCriteria.tipoVehiculo();
        espacioCriteria.fotoEspacioId();
        espacioCriteria.reservaId();
        espacioCriteria.registroEntradaSalidaId();
        espacioCriteria.sitioId();
        espacioCriteria.distinct();
    }

    private static Condition<EspacioCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getNumero()) &&
                condition.apply(criteria.getLargo()) &&
                condition.apply(criteria.getAncho()) &&
                condition.apply(criteria.getAlturaMaxima()) &&
                condition.apply(criteria.getTipoVehiculo()) &&
                condition.apply(criteria.getFotoEspacioId()) &&
                condition.apply(criteria.getReservaId()) &&
                condition.apply(criteria.getRegistroEntradaSalidaId()) &&
                condition.apply(criteria.getSitioId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EspacioCriteria> copyFiltersAre(EspacioCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNumero(), copy.getNumero()) &&
                condition.apply(criteria.getLargo(), copy.getLargo()) &&
                condition.apply(criteria.getAncho(), copy.getAncho()) &&
                condition.apply(criteria.getAlturaMaxima(), copy.getAlturaMaxima()) &&
                condition.apply(criteria.getTipoVehiculo(), copy.getTipoVehiculo()) &&
                condition.apply(criteria.getFotoEspacioId(), copy.getFotoEspacioId()) &&
                condition.apply(criteria.getReservaId(), copy.getReservaId()) &&
                condition.apply(criteria.getRegistroEntradaSalidaId(), copy.getRegistroEntradaSalidaId()) &&
                condition.apply(criteria.getSitioId(), copy.getSitioId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
