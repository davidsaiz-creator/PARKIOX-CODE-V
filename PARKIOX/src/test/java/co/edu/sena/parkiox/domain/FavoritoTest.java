package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.FavoritoTestSamples.*;
import static co.edu.sena.parkiox.domain.SitioTestSamples.*;
import static co.edu.sena.parkiox.domain.UsuarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FavoritoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Favorito.class);
        Favorito favorito1 = getFavoritoSample1();
        Favorito favorito2 = new Favorito();
        assertThat(favorito1).isNotEqualTo(favorito2);

        favorito2.setId(favorito1.getId());
        assertThat(favorito1).isEqualTo(favorito2);

        favorito2 = getFavoritoSample2();
        assertThat(favorito1).isNotEqualTo(favorito2);
    }

    @Test
    void sitioTest() {
        Favorito favorito = getFavoritoRandomSampleGenerator();
        Sitio sitioBack = getSitioRandomSampleGenerator();

        favorito.setSitio(sitioBack);
        assertThat(favorito.getSitio()).isEqualTo(sitioBack);

        favorito.sitio(null);
        assertThat(favorito.getSitio()).isNull();
    }

    @Test
    void usuarioTest() {
        Favorito favorito = getFavoritoRandomSampleGenerator();
        Usuario usuarioBack = getUsuarioRandomSampleGenerator();

        favorito.setUsuario(usuarioBack);
        assertThat(favorito.getUsuario()).isEqualTo(usuarioBack);

        favorito.usuario(null);
        assertThat(favorito.getUsuario()).isNull();
    }
}
