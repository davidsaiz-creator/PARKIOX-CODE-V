package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.HistorialTestSamples.*;
import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.UsuarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HistorialTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Historial.class);
        Historial historial1 = getHistorialSample1();
        Historial historial2 = new Historial();
        assertThat(historial1).isNotEqualTo(historial2);

        historial2.setId(historial1.getId());
        assertThat(historial1).isEqualTo(historial2);

        historial2 = getHistorialSample2();
        assertThat(historial1).isNotEqualTo(historial2);
    }

    @Test
    void registroEntradaSalidaTest() {
        Historial historial = getHistorialRandomSampleGenerator();
        RegistroEntradaSalida registroEntradaSalidaBack = getRegistroEntradaSalidaRandomSampleGenerator();

        historial.setRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(historial.getRegistroEntradaSalida()).isEqualTo(registroEntradaSalidaBack);

        historial.registroEntradaSalida(null);
        assertThat(historial.getRegistroEntradaSalida()).isNull();
    }

    @Test
    void reservaTest() {
        Historial historial = getHistorialRandomSampleGenerator();
        Reserva reservaBack = getReservaRandomSampleGenerator();

        historial.setReserva(reservaBack);
        assertThat(historial.getReserva()).isEqualTo(reservaBack);

        historial.reserva(null);
        assertThat(historial.getReserva()).isNull();
    }

    @Test
    void usuarioTest() {
        Historial historial = getHistorialRandomSampleGenerator();
        Usuario usuarioBack = getUsuarioRandomSampleGenerator();

        historial.setUsuario(usuarioBack);
        assertThat(historial.getUsuario()).isEqualTo(usuarioBack);

        historial.usuario(null);
        assertThat(historial.getUsuario()).isNull();
    }
}
