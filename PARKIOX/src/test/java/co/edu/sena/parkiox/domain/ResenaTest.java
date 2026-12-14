package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.ResenaTestSamples.*;
import static co.edu.sena.parkiox.domain.ReservaTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ResenaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Resena.class);
        Resena resena1 = getResenaSample1();
        Resena resena2 = new Resena();
        assertThat(resena1).isNotEqualTo(resena2);

        resena2.setId(resena1.getId());
        assertThat(resena1).isEqualTo(resena2);

        resena2 = getResenaSample2();
        assertThat(resena1).isNotEqualTo(resena2);
    }

    @Test
    void reservaTest() {
        Resena resena = getResenaRandomSampleGenerator();
        Reserva reservaBack = getReservaRandomSampleGenerator();

        resena.setReserva(reservaBack);
        assertThat(resena.getReserva()).isEqualTo(reservaBack);

        resena.reserva(null);
        assertThat(resena.getReserva()).isNull();
    }

    @Test
    void sitioTest() {
        Resena resena = getResenaRandomSampleGenerator();
        Sitio sitioBack = getSitioRandomSampleGenerator();

        resena.setSitio(sitioBack);
        assertThat(resena.getSitio()).isEqualTo(sitioBack);

        resena.sitio(null);
        assertThat(resena.getSitio()).isNull();
    }
}
