package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.CuentaTestSamples.*;
import static co.edu.sena.parkiox.domain.CuentaVehiculoTestSamples.*;
import static co.edu.sena.parkiox.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CuentaVehiculoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CuentaVehiculo.class);
        CuentaVehiculo cuentaVehiculo1 = getCuentaVehiculoSample1();
        CuentaVehiculo cuentaVehiculo2 = new CuentaVehiculo();
        assertThat(cuentaVehiculo1).isNotEqualTo(cuentaVehiculo2);

        cuentaVehiculo2.setId(cuentaVehiculo1.getId());
        assertThat(cuentaVehiculo1).isEqualTo(cuentaVehiculo2);

        cuentaVehiculo2 = getCuentaVehiculoSample2();
        assertThat(cuentaVehiculo1).isNotEqualTo(cuentaVehiculo2);
    }

    @Test
    void cuentaTest() {
        CuentaVehiculo cuentaVehiculo = getCuentaVehiculoRandomSampleGenerator();
        Cuenta cuentaBack = getCuentaRandomSampleGenerator();

        cuentaVehiculo.setCuenta(cuentaBack);
        assertThat(cuentaVehiculo.getCuenta()).isEqualTo(cuentaBack);

        cuentaVehiculo.cuenta(null);
        assertThat(cuentaVehiculo.getCuenta()).isNull();
    }

    @Test
    void vehiculoTest() {
        CuentaVehiculo cuentaVehiculo = getCuentaVehiculoRandomSampleGenerator();
        Vehiculo vehiculoBack = getVehiculoRandomSampleGenerator();

        cuentaVehiculo.setVehiculo(vehiculoBack);
        assertThat(cuentaVehiculo.getVehiculo()).isEqualTo(vehiculoBack);

        cuentaVehiculo.vehiculo(null);
        assertThat(cuentaVehiculo.getVehiculo()).isNull();
    }
}
