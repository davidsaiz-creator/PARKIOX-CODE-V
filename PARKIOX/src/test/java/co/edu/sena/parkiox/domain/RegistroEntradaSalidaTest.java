package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.EspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.HistorialTestSamples.*;
import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaTestSamples.*;
import static co.edu.sena.parkiox.domain.TarifaTestSamples.*;
import static co.edu.sena.parkiox.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class RegistroEntradaSalidaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RegistroEntradaSalida.class);
        RegistroEntradaSalida registroEntradaSalida1 = getRegistroEntradaSalidaSample1();
        RegistroEntradaSalida registroEntradaSalida2 = new RegistroEntradaSalida();
        assertThat(registroEntradaSalida1).isNotEqualTo(registroEntradaSalida2);

        registroEntradaSalida2.setId(registroEntradaSalida1.getId());
        assertThat(registroEntradaSalida1).isEqualTo(registroEntradaSalida2);

        registroEntradaSalida2 = getRegistroEntradaSalidaSample2();
        assertThat(registroEntradaSalida1).isNotEqualTo(registroEntradaSalida2);
    }

    @Test
    void historialTest() {
        RegistroEntradaSalida registroEntradaSalida = getRegistroEntradaSalidaRandomSampleGenerator();
        Historial historialBack = getHistorialRandomSampleGenerator();

        registroEntradaSalida.addHistorial(historialBack);
        assertThat(registroEntradaSalida.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getRegistroEntradaSalida()).isEqualTo(registroEntradaSalida);

        registroEntradaSalida.removeHistorial(historialBack);
        assertThat(registroEntradaSalida.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getRegistroEntradaSalida()).isNull();

        registroEntradaSalida.historials(new HashSet<>(Set.of(historialBack)));
        assertThat(registroEntradaSalida.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getRegistroEntradaSalida()).isEqualTo(registroEntradaSalida);

        registroEntradaSalida.setHistorials(new HashSet<>());
        assertThat(registroEntradaSalida.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getRegistroEntradaSalida()).isNull();
    }

    @Test
    void espacioTest() {
        RegistroEntradaSalida registroEntradaSalida = getRegistroEntradaSalidaRandomSampleGenerator();
        Espacio espacioBack = getEspacioRandomSampleGenerator();

        registroEntradaSalida.setEspacio(espacioBack);
        assertThat(registroEntradaSalida.getEspacio()).isEqualTo(espacioBack);

        registroEntradaSalida.espacio(null);
        assertThat(registroEntradaSalida.getEspacio()).isNull();
    }

    @Test
    void tarifaTest() {
        RegistroEntradaSalida registroEntradaSalida = getRegistroEntradaSalidaRandomSampleGenerator();
        Tarifa tarifaBack = getTarifaRandomSampleGenerator();

        registroEntradaSalida.setTarifa(tarifaBack);
        assertThat(registroEntradaSalida.getTarifa()).isEqualTo(tarifaBack);

        registroEntradaSalida.tarifa(null);
        assertThat(registroEntradaSalida.getTarifa()).isNull();
    }

    @Test
    void vehiculoTest() {
        RegistroEntradaSalida registroEntradaSalida = getRegistroEntradaSalidaRandomSampleGenerator();
        Vehiculo vehiculoBack = getVehiculoRandomSampleGenerator();

        registroEntradaSalida.setVehiculo(vehiculoBack);
        assertThat(registroEntradaSalida.getVehiculo()).isEqualTo(vehiculoBack);

        registroEntradaSalida.vehiculo(null);
        assertThat(registroEntradaSalida.getVehiculo()).isNull();
    }
}
