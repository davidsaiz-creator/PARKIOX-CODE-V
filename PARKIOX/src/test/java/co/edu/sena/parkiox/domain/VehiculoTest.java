package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.CuentaVehiculoTestSamples.*;
import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class VehiculoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Vehiculo.class);
        Vehiculo vehiculo1 = getVehiculoSample1();
        Vehiculo vehiculo2 = new Vehiculo();
        assertThat(vehiculo1).isNotEqualTo(vehiculo2);

        vehiculo2.setId(vehiculo1.getId());
        assertThat(vehiculo1).isEqualTo(vehiculo2);

        vehiculo2 = getVehiculoSample2();
        assertThat(vehiculo1).isNotEqualTo(vehiculo2);
    }

    @Test
    void cuentaVehiculoTest() {
        Vehiculo vehiculo = getVehiculoRandomSampleGenerator();
        CuentaVehiculo cuentaVehiculoBack = getCuentaVehiculoRandomSampleGenerator();

        vehiculo.addCuentaVehiculo(cuentaVehiculoBack);
        assertThat(vehiculo.getCuentaVehiculos()).containsOnly(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.removeCuentaVehiculo(cuentaVehiculoBack);
        assertThat(vehiculo.getCuentaVehiculos()).doesNotContain(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getVehiculo()).isNull();

        vehiculo.cuentaVehiculos(new HashSet<>(Set.of(cuentaVehiculoBack)));
        assertThat(vehiculo.getCuentaVehiculos()).containsOnly(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.setCuentaVehiculos(new HashSet<>());
        assertThat(vehiculo.getCuentaVehiculos()).doesNotContain(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getVehiculo()).isNull();
    }

    @Test
    void reservaTest() {
        Vehiculo vehiculo = getVehiculoRandomSampleGenerator();
        Reserva reservaBack = getReservaRandomSampleGenerator();

        vehiculo.addReserva(reservaBack);
        assertThat(vehiculo.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.removeReserva(reservaBack);
        assertThat(vehiculo.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getVehiculo()).isNull();

        vehiculo.reservas(new HashSet<>(Set.of(reservaBack)));
        assertThat(vehiculo.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.setReservas(new HashSet<>());
        assertThat(vehiculo.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getVehiculo()).isNull();
    }

    @Test
    void registroEntradaSalidaTest() {
        Vehiculo vehiculo = getVehiculoRandomSampleGenerator();
        RegistroEntradaSalida registroEntradaSalidaBack = getRegistroEntradaSalidaRandomSampleGenerator();

        vehiculo.addRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(vehiculo.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.removeRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(vehiculo.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getVehiculo()).isNull();

        vehiculo.registroEntradaSalidas(new HashSet<>(Set.of(registroEntradaSalidaBack)));
        assertThat(vehiculo.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getVehiculo()).isEqualTo(vehiculo);

        vehiculo.setRegistroEntradaSalidas(new HashSet<>());
        assertThat(vehiculo.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getVehiculo()).isNull();
    }
}
