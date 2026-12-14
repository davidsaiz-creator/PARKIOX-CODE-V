package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.HorarioTarifaTestSamples.*;
import static co.edu.sena.parkiox.domain.TarifaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HorarioTarifaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HorarioTarifa.class);
        HorarioTarifa horarioTarifa1 = getHorarioTarifaSample1();
        HorarioTarifa horarioTarifa2 = new HorarioTarifa();
        assertThat(horarioTarifa1).isNotEqualTo(horarioTarifa2);

        horarioTarifa2.setId(horarioTarifa1.getId());
        assertThat(horarioTarifa1).isEqualTo(horarioTarifa2);

        horarioTarifa2 = getHorarioTarifaSample2();
        assertThat(horarioTarifa1).isNotEqualTo(horarioTarifa2);
    }

    @Test
    void tarifaTest() {
        HorarioTarifa horarioTarifa = getHorarioTarifaRandomSampleGenerator();
        Tarifa tarifaBack = getTarifaRandomSampleGenerator();

        horarioTarifa.setTarifa(tarifaBack);
        assertThat(horarioTarifa.getTarifa()).isEqualTo(tarifaBack);

        horarioTarifa.tarifa(null);
        assertThat(horarioTarifa.getTarifa()).isNull();
    }
}
