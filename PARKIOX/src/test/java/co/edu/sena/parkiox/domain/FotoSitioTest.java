package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.FotoSitioTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FotoSitioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FotoSitio.class);
        FotoSitio fotoSitio1 = getFotoSitioSample1();
        FotoSitio fotoSitio2 = new FotoSitio();
        assertThat(fotoSitio1).isNotEqualTo(fotoSitio2);

        fotoSitio2.setId(fotoSitio1.getId());
        assertThat(fotoSitio1).isEqualTo(fotoSitio2);

        fotoSitio2 = getFotoSitioSample2();
        assertThat(fotoSitio1).isNotEqualTo(fotoSitio2);
    }

    @Test
    void sitioTest() {
        FotoSitio fotoSitio = getFotoSitioRandomSampleGenerator();
        Sitio sitioBack = getSitioRandomSampleGenerator();

        fotoSitio.setSitio(sitioBack);
        assertThat(fotoSitio.getSitio()).isEqualTo(sitioBack);

        fotoSitio.sitio(null);
        assertThat(fotoSitio.getSitio()).isNull();
    }
}
