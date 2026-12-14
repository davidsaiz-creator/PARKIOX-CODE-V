package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.EspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.FotoEspacioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FotoEspacioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FotoEspacio.class);
        FotoEspacio fotoEspacio1 = getFotoEspacioSample1();
        FotoEspacio fotoEspacio2 = new FotoEspacio();
        assertThat(fotoEspacio1).isNotEqualTo(fotoEspacio2);

        fotoEspacio2.setId(fotoEspacio1.getId());
        assertThat(fotoEspacio1).isEqualTo(fotoEspacio2);

        fotoEspacio2 = getFotoEspacioSample2();
        assertThat(fotoEspacio1).isNotEqualTo(fotoEspacio2);
    }

    @Test
    void espacioTest() {
        FotoEspacio fotoEspacio = getFotoEspacioRandomSampleGenerator();
        Espacio espacioBack = getEspacioRandomSampleGenerator();

        fotoEspacio.setEspacio(espacioBack);
        assertThat(fotoEspacio.getEspacio()).isEqualTo(espacioBack);

        fotoEspacio.espacio(null);
        assertThat(fotoEspacio.getEspacio()).isNull();
    }
}
