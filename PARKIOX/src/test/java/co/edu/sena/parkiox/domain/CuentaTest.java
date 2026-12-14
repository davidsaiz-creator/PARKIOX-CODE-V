package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.CuentaTestSamples.*;
import static co.edu.sena.parkiox.domain.CuentaVehiculoTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.UsuarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CuentaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cuenta.class);
        Cuenta cuenta1 = getCuentaSample1();
        Cuenta cuenta2 = new Cuenta();
        assertThat(cuenta1).isNotEqualTo(cuenta2);

        cuenta2.setId(cuenta1.getId());
        assertThat(cuenta1).isEqualTo(cuenta2);

        cuenta2 = getCuentaSample2();
        assertThat(cuenta1).isNotEqualTo(cuenta2);
    }

    @Test
    void usuarioTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        Usuario usuarioBack = getUsuarioRandomSampleGenerator();

        cuenta.setUsuario(usuarioBack);
        assertThat(cuenta.getUsuario()).isEqualTo(usuarioBack);

        cuenta.usuario(null);
        assertThat(cuenta.getUsuario()).isNull();
    }

    @Test
    void cuentaVehiculoTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        CuentaVehiculo cuentaVehiculoBack = getCuentaVehiculoRandomSampleGenerator();

        cuenta.addCuentaVehiculo(cuentaVehiculoBack);
        assertThat(cuenta.getCuentaVehiculos()).containsOnly(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getCuenta()).isEqualTo(cuenta);

        cuenta.removeCuentaVehiculo(cuentaVehiculoBack);
        assertThat(cuenta.getCuentaVehiculos()).doesNotContain(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getCuenta()).isNull();

        cuenta.cuentaVehiculos(new HashSet<>(Set.of(cuentaVehiculoBack)));
        assertThat(cuenta.getCuentaVehiculos()).containsOnly(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getCuenta()).isEqualTo(cuenta);

        cuenta.setCuentaVehiculos(new HashSet<>());
        assertThat(cuenta.getCuentaVehiculos()).doesNotContain(cuentaVehiculoBack);
        assertThat(cuentaVehiculoBack.getCuenta()).isNull();
    }

    @Test
    void reservaTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        Reserva reservaBack = getReservaRandomSampleGenerator();

        cuenta.addReserva(reservaBack);
        assertThat(cuenta.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getCuenta()).isEqualTo(cuenta);

        cuenta.removeReserva(reservaBack);
        assertThat(cuenta.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getCuenta()).isNull();

        cuenta.reservas(new HashSet<>(Set.of(reservaBack)));
        assertThat(cuenta.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getCuenta()).isEqualTo(cuenta);

        cuenta.setReservas(new HashSet<>());
        assertThat(cuenta.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getCuenta()).isNull();
    }
}
