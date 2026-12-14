package co.edu.sena.parkiox.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SitioCriteriaTest {

    @Test
    void newSitioCriteriaHasAllFiltersNullTest() {
        var sitioCriteria = new SitioCriteria();
        assertThat(sitioCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void sitioCriteriaFluentMethodsCreatesFiltersTest() {
        var sitioCriteria = new SitioCriteria();

        setAllFilters(sitioCriteria);

        assertThat(sitioCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void sitioCriteriaCopyCreatesNullFilterTest() {
        var sitioCriteria = new SitioCriteria();
        var copy = sitioCriteria.copy();

        assertThat(sitioCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(sitioCriteria)
        );
    }

    @Test
    void sitioCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var sitioCriteria = new SitioCriteria();
        setAllFilters(sitioCriteria);

        var copy = sitioCriteria.copy();

        assertThat(sitioCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(sitioCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var sitioCriteria = new SitioCriteria();

        assertThat(sitioCriteria).hasToString("SitioCriteria{}");
    }

    private static void setAllFilters(SitioCriteria sitioCriteria) {
        sitioCriteria.id();
        sitioCriteria.nombre();
        sitioCriteria.direccion();
        sitioCriteria.telefono();
        sitioCriteria.horarioApertura();
        sitioCriteria.horarioCierre();
        sitioCriteria.descripcion();
        sitioCriteria.urlCertificadoCtl();
        sitioCriteria.fotoSitioId();
        sitioCriteria.espacioId();
        sitioCriteria.tarifaId();
        sitioCriteria.favoritoId();
        sitioCriteria.resenaId();
        sitioCriteria.distinct();
    }

    private static Condition<SitioCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getNombre()) &&
                condition.apply(criteria.getDireccion()) &&
                condition.apply(criteria.getTelefono()) &&
                condition.apply(criteria.getHorarioApertura()) &&
                condition.apply(criteria.getHorarioCierre()) &&
                condition.apply(criteria.getDescripcion()) &&
                condition.apply(criteria.getUrlCertificadoCtl()) &&
                condition.apply(criteria.getFotoSitioId()) &&
                condition.apply(criteria.getEspacioId()) &&
                condition.apply(criteria.getTarifaId()) &&
                condition.apply(criteria.getFavoritoId()) &&
                condition.apply(criteria.getResenaId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SitioCriteria> copyFiltersAre(SitioCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNombre(), copy.getNombre()) &&
                condition.apply(criteria.getDireccion(), copy.getDireccion()) &&
                condition.apply(criteria.getTelefono(), copy.getTelefono()) &&
                condition.apply(criteria.getHorarioApertura(), copy.getHorarioApertura()) &&
                condition.apply(criteria.getHorarioCierre(), copy.getHorarioCierre()) &&
                condition.apply(criteria.getDescripcion(), copy.getDescripcion()) &&
                condition.apply(criteria.getUrlCertificadoCtl(), copy.getUrlCertificadoCtl()) &&
                condition.apply(criteria.getFotoSitioId(), copy.getFotoSitioId()) &&
                condition.apply(criteria.getEspacioId(), copy.getEspacioId()) &&
                condition.apply(criteria.getTarifaId(), copy.getTarifaId()) &&
                condition.apply(criteria.getFavoritoId(), copy.getFavoritoId()) &&
                condition.apply(criteria.getResenaId(), copy.getResenaId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
