package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.HorarioTarifaTestSamples.*;
import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static co.edu.sena.parkiox.domain.TarifaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TarifaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Tarifa.class);
        Tarifa tarifa1 = getTarifaSample1();
        Tarifa tarifa2 = new Tarifa();
        assertThat(tarifa1).isNotEqualTo(tarifa2);

        tarifa2.setId(tarifa1.getId());
        assertThat(tarifa1).isEqualTo(tarifa2);

        tarifa2 = getTarifaSample2();
        assertThat(tarifa1).isNotEqualTo(tarifa2);
    }

    @Test
    void horarioTarifaTest() {
        Tarifa tarifa = getTarifaRandomSampleGenerator();
        HorarioTarifa horarioTarifaBack = getHorarioTarifaRandomSampleGenerator();

        tarifa.addHorarioTarifa(horarioTarifaBack);
        assertThat(tarifa.getHorarioTarifas()).containsOnly(horarioTarifaBack);
        assertThat(horarioTarifaBack.getTarifa()).isEqualTo(tarifa);

        tarifa.removeHorarioTarifa(horarioTarifaBack);
        assertThat(tarifa.getHorarioTarifas()).doesNotContain(horarioTarifaBack);
        assertThat(horarioTarifaBack.getTarifa()).isNull();

        tarifa.horarioTarifas(new HashSet<>(Set.of(horarioTarifaBack)));
        assertThat(tarifa.getHorarioTarifas()).containsOnly(horarioTarifaBack);
        assertThat(horarioTarifaBack.getTarifa()).isEqualTo(tarifa);

        tarifa.setHorarioTarifas(new HashSet<>());
        assertThat(tarifa.getHorarioTarifas()).doesNotContain(horarioTarifaBack);
        assertThat(horarioTarifaBack.getTarifa()).isNull();
    }

    @Test
    void registroEntradaSalidaTest() {
        Tarifa tarifa = getTarifaRandomSampleGenerator();
        RegistroEntradaSalida registroEntradaSalidaBack = getRegistroEntradaSalidaRandomSampleGenerator();

        tarifa.addRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(tarifa.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getTarifa()).isEqualTo(tarifa);

        tarifa.removeRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(tarifa.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getTarifa()).isNull();

        tarifa.registroEntradaSalidas(new HashSet<>(Set.of(registroEntradaSalidaBack)));
        assertThat(tarifa.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getTarifa()).isEqualTo(tarifa);

        tarifa.setRegistroEntradaSalidas(new HashSet<>());
        assertThat(tarifa.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getTarifa()).isNull();
    }

    @Test
    void sitioTest() {
        Tarifa tarifa = getTarifaRandomSampleGenerator();
        Sitio sitioBack = getSitioRandomSampleGenerator();

        tarifa.setSitio(sitioBack);
        assertThat(tarifa.getSitio()).isEqualTo(sitioBack);

        tarifa.sitio(null);
        assertThat(tarifa.getSitio()).isNull();
    }
}
