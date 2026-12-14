package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.CuentaTestSamples.*;
import static co.edu.sena.parkiox.domain.EspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.HistorialTestSamples.*;
import static co.edu.sena.parkiox.domain.PagoTestSamples.*;
import static co.edu.sena.parkiox.domain.ResenaTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.VehiculoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ReservaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Reserva.class);
        Reserva reserva1 = getReservaSample1();
        Reserva reserva2 = new Reserva();
        assertThat(reserva1).isNotEqualTo(reserva2);

        reserva2.setId(reserva1.getId());
        assertThat(reserva1).isEqualTo(reserva2);

        reserva2 = getReservaSample2();
        assertThat(reserva1).isNotEqualTo(reserva2);
    }

    @Test
    void historialTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Historial historialBack = getHistorialRandomSampleGenerator();

        reserva.addHistorial(historialBack);
        assertThat(reserva.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getReserva()).isEqualTo(reserva);

        reserva.removeHistorial(historialBack);
        assertThat(reserva.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getReserva()).isNull();

        reserva.historials(new HashSet<>(Set.of(historialBack)));
        assertThat(reserva.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getReserva()).isEqualTo(reserva);

        reserva.setHistorials(new HashSet<>());
        assertThat(reserva.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getReserva()).isNull();
    }

    @Test
    void resenaTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Resena resenaBack = getResenaRandomSampleGenerator();

        reserva.addResena(resenaBack);
        assertThat(reserva.getResenas()).containsOnly(resenaBack);
        assertThat(resenaBack.getReserva()).isEqualTo(reserva);

        reserva.removeResena(resenaBack);
        assertThat(reserva.getResenas()).doesNotContain(resenaBack);
        assertThat(resenaBack.getReserva()).isNull();

        reserva.resenas(new HashSet<>(Set.of(resenaBack)));
        assertThat(reserva.getResenas()).containsOnly(resenaBack);
        assertThat(resenaBack.getReserva()).isEqualTo(reserva);

        reserva.setResenas(new HashSet<>());
        assertThat(reserva.getResenas()).doesNotContain(resenaBack);
        assertThat(resenaBack.getReserva()).isNull();
    }

    @Test
    void pagoTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Pago pagoBack = getPagoRandomSampleGenerator();

        reserva.addPago(pagoBack);
        assertThat(reserva.getPagos()).containsOnly(pagoBack);
        assertThat(pagoBack.getReserva()).isEqualTo(reserva);

        reserva.removePago(pagoBack);
        assertThat(reserva.getPagos()).doesNotContain(pagoBack);
        assertThat(pagoBack.getReserva()).isNull();

        reserva.pagos(new HashSet<>(Set.of(pagoBack)));
        assertThat(reserva.getPagos()).containsOnly(pagoBack);
        assertThat(pagoBack.getReserva()).isEqualTo(reserva);

        reserva.setPagos(new HashSet<>());
        assertThat(reserva.getPagos()).doesNotContain(pagoBack);
        assertThat(pagoBack.getReserva()).isNull();
    }

    @Test
    void cuentaTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Cuenta cuentaBack = getCuentaRandomSampleGenerator();

        reserva.setCuenta(cuentaBack);
        assertThat(reserva.getCuenta()).isEqualTo(cuentaBack);

        reserva.cuenta(null);
        assertThat(reserva.getCuenta()).isNull();
    }

    @Test
    void vehiculoTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Vehiculo vehiculoBack = getVehiculoRandomSampleGenerator();

        reserva.setVehiculo(vehiculoBack);
        assertThat(reserva.getVehiculo()).isEqualTo(vehiculoBack);

        reserva.vehiculo(null);
        assertThat(reserva.getVehiculo()).isNull();
    }

    @Test
    void espacioTest() {
        Reserva reserva = getReservaRandomSampleGenerator();
        Espacio espacioBack = getEspacioRandomSampleGenerator();

        reserva.setEspacio(espacioBack);
        assertThat(reserva.getEspacio()).isEqualTo(espacioBack);

        reserva.espacio(null);
        assertThat(reserva.getEspacio()).isNull();
    }
}
