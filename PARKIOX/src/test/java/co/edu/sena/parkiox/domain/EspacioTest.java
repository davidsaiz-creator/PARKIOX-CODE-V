package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.EspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.FotoEspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.RegistroEntradaSalidaTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class EspacioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Espacio.class);
        Espacio espacio1 = getEspacioSample1();
        Espacio espacio2 = new Espacio();
        assertThat(espacio1).isNotEqualTo(espacio2);

        espacio2.setId(espacio1.getId());
        assertThat(espacio1).isEqualTo(espacio2);

        espacio2 = getEspacioSample2();
        assertThat(espacio1).isNotEqualTo(espacio2);
    }

    @Test
    void fotoEspacioTest() {
        Espacio espacio = getEspacioRandomSampleGenerator();
        FotoEspacio fotoEspacioBack = getFotoEspacioRandomSampleGenerator();

        espacio.addFotoEspacio(fotoEspacioBack);
        assertThat(espacio.getFotoEspacios()).containsOnly(fotoEspacioBack);
        assertThat(fotoEspacioBack.getEspacio()).isEqualTo(espacio);

        espacio.removeFotoEspacio(fotoEspacioBack);
        assertThat(espacio.getFotoEspacios()).doesNotContain(fotoEspacioBack);
        assertThat(fotoEspacioBack.getEspacio()).isNull();

        espacio.fotoEspacios(new HashSet<>(Set.of(fotoEspacioBack)));
        assertThat(espacio.getFotoEspacios()).containsOnly(fotoEspacioBack);
        assertThat(fotoEspacioBack.getEspacio()).isEqualTo(espacio);

        espacio.setFotoEspacios(new HashSet<>());
        assertThat(espacio.getFotoEspacios()).doesNotContain(fotoEspacioBack);
        assertThat(fotoEspacioBack.getEspacio()).isNull();
    }

    @Test
    void reservaTest() {
        Espacio espacio = getEspacioRandomSampleGenerator();
        Reserva reservaBack = getReservaRandomSampleGenerator();

        espacio.addReserva(reservaBack);
        assertThat(espacio.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getEspacio()).isEqualTo(espacio);

        espacio.removeReserva(reservaBack);
        assertThat(espacio.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getEspacio()).isNull();

        espacio.reservas(new HashSet<>(Set.of(reservaBack)));
        assertThat(espacio.getReservas()).containsOnly(reservaBack);
        assertThat(reservaBack.getEspacio()).isEqualTo(espacio);

        espacio.setReservas(new HashSet<>());
        assertThat(espacio.getReservas()).doesNotContain(reservaBack);
        assertThat(reservaBack.getEspacio()).isNull();
    }

    @Test
    void registroEntradaSalidaTest() {
        Espacio espacio = getEspacioRandomSampleGenerator();
        RegistroEntradaSalida registroEntradaSalidaBack = getRegistroEntradaSalidaRandomSampleGenerator();

        espacio.addRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(espacio.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getEspacio()).isEqualTo(espacio);

        espacio.removeRegistroEntradaSalida(registroEntradaSalidaBack);
        assertThat(espacio.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getEspacio()).isNull();

        espacio.registroEntradaSalidas(new HashSet<>(Set.of(registroEntradaSalidaBack)));
        assertThat(espacio.getRegistroEntradaSalidas()).containsOnly(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getEspacio()).isEqualTo(espacio);

        espacio.setRegistroEntradaSalidas(new HashSet<>());
        assertThat(espacio.getRegistroEntradaSalidas()).doesNotContain(registroEntradaSalidaBack);
        assertThat(registroEntradaSalidaBack.getEspacio()).isNull();
    }

    @Test
    void sitioTest() {
        Espacio espacio = getEspacioRandomSampleGenerator();
        Sitio sitioBack = getSitioRandomSampleGenerator();

        espacio.setSitio(sitioBack);
        assertThat(espacio.getSitio()).isEqualTo(sitioBack);

        espacio.sitio(null);
        assertThat(espacio.getSitio()).isNull();
    }
}
