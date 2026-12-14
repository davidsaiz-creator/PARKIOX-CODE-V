package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.EspacioTestSamples.*;
import static co.edu.sena.parkiox.domain.FavoritoTestSamples.*;
import static co.edu.sena.parkiox.domain.FotoSitioTestSamples.*;
import static co.edu.sena.parkiox.domain.ResenaTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static co.edu.sena.parkiox.domain.TarifaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SitioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Sitio.class);
        Sitio sitio1 = getSitioSample1();
        Sitio sitio2 = new Sitio();
        assertThat(sitio1).isNotEqualTo(sitio2);

        sitio2.setId(sitio1.getId());
        assertThat(sitio1).isEqualTo(sitio2);

        sitio2 = getSitioSample2();
        assertThat(sitio1).isNotEqualTo(sitio2);
    }

    @Test
    void fotoSitioTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        FotoSitio fotoSitioBack = getFotoSitioRandomSampleGenerator();

        sitio.addFotoSitio(fotoSitioBack);
        assertThat(sitio.getFotoSitios()).containsOnly(fotoSitioBack);
        assertThat(fotoSitioBack.getSitio()).isEqualTo(sitio);

        sitio.removeFotoSitio(fotoSitioBack);
        assertThat(sitio.getFotoSitios()).doesNotContain(fotoSitioBack);
        assertThat(fotoSitioBack.getSitio()).isNull();

        sitio.fotoSitios(new HashSet<>(Set.of(fotoSitioBack)));
        assertThat(sitio.getFotoSitios()).containsOnly(fotoSitioBack);
        assertThat(fotoSitioBack.getSitio()).isEqualTo(sitio);

        sitio.setFotoSitios(new HashSet<>());
        assertThat(sitio.getFotoSitios()).doesNotContain(fotoSitioBack);
        assertThat(fotoSitioBack.getSitio()).isNull();
    }

    @Test
    void espacioTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Espacio espacioBack = getEspacioRandomSampleGenerator();

        sitio.addEspacio(espacioBack);
        assertThat(sitio.getEspacios()).containsOnly(espacioBack);
        assertThat(espacioBack.getSitio()).isEqualTo(sitio);

        sitio.removeEspacio(espacioBack);
        assertThat(sitio.getEspacios()).doesNotContain(espacioBack);
        assertThat(espacioBack.getSitio()).isNull();

        sitio.espacios(new HashSet<>(Set.of(espacioBack)));
        assertThat(sitio.getEspacios()).containsOnly(espacioBack);
        assertThat(espacioBack.getSitio()).isEqualTo(sitio);

        sitio.setEspacios(new HashSet<>());
        assertThat(sitio.getEspacios()).doesNotContain(espacioBack);
        assertThat(espacioBack.getSitio()).isNull();
    }

    @Test
    void tarifaTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Tarifa tarifaBack = getTarifaRandomSampleGenerator();

        sitio.addTarifa(tarifaBack);
        assertThat(sitio.getTarifas()).containsOnly(tarifaBack);
        assertThat(tarifaBack.getSitio()).isEqualTo(sitio);

        sitio.removeTarifa(tarifaBack);
        assertThat(sitio.getTarifas()).doesNotContain(tarifaBack);
        assertThat(tarifaBack.getSitio()).isNull();

        sitio.tarifas(new HashSet<>(Set.of(tarifaBack)));
        assertThat(sitio.getTarifas()).containsOnly(tarifaBack);
        assertThat(tarifaBack.getSitio()).isEqualTo(sitio);

        sitio.setTarifas(new HashSet<>());
        assertThat(sitio.getTarifas()).doesNotContain(tarifaBack);
        assertThat(tarifaBack.getSitio()).isNull();
    }

    @Test
    void favoritoTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Favorito favoritoBack = getFavoritoRandomSampleGenerator();

        sitio.addFavorito(favoritoBack);
        assertThat(sitio.getFavoritos()).containsOnly(favoritoBack);
        assertThat(favoritoBack.getSitio()).isEqualTo(sitio);

        sitio.removeFavorito(favoritoBack);
        assertThat(sitio.getFavoritos()).doesNotContain(favoritoBack);
        assertThat(favoritoBack.getSitio()).isNull();

        sitio.favoritos(new HashSet<>(Set.of(favoritoBack)));
        assertThat(sitio.getFavoritos()).containsOnly(favoritoBack);
        assertThat(favoritoBack.getSitio()).isEqualTo(sitio);

        sitio.setFavoritos(new HashSet<>());
        assertThat(sitio.getFavoritos()).doesNotContain(favoritoBack);
        assertThat(favoritoBack.getSitio()).isNull();
    }

    @Test
    void resenaTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Resena resenaBack = getResenaRandomSampleGenerator();

        sitio.addResena(resenaBack);
        assertThat(sitio.getResenas()).containsOnly(resenaBack);
        assertThat(resenaBack.getSitio()).isEqualTo(sitio);

        sitio.removeResena(resenaBack);
        assertThat(sitio.getResenas()).doesNotContain(resenaBack);
        assertThat(resenaBack.getSitio()).isNull();

        sitio.resenas(new HashSet<>(Set.of(resenaBack)));
        assertThat(sitio.getResenas()).containsOnly(resenaBack);
        assertThat(resenaBack.getSitio()).isEqualTo(sitio);

        sitio.setResenas(new HashSet<>());
        assertThat(sitio.getResenas()).doesNotContain(resenaBack);
        assertThat(resenaBack.getSitio()).isNull();
    }
}
