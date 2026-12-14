package co.edu.sena.parkiox.domain;

import static co.edu.sena.parkiox.domain.CuentaTestSamples.*;
import static co.edu.sena.parkiox.domain.FavoritoTestSamples.*;
import static co.edu.sena.parkiox.domain.HistorialTestSamples.*;
import static co.edu.sena.parkiox.domain.UsuarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.parkiox.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class UsuarioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Usuario.class);
        Usuario usuario1 = getUsuarioSample1();
        Usuario usuario2 = new Usuario();
        assertThat(usuario1).isNotEqualTo(usuario2);

        usuario2.setId(usuario1.getId());
        assertThat(usuario1).isEqualTo(usuario2);

        usuario2 = getUsuarioSample2();
        assertThat(usuario1).isNotEqualTo(usuario2);
    }

    @Test
    void favoritoTest() {
        Usuario usuario = getUsuarioRandomSampleGenerator();
        Favorito favoritoBack = getFavoritoRandomSampleGenerator();

        usuario.addFavorito(favoritoBack);
        assertThat(usuario.getFavoritos()).containsOnly(favoritoBack);
        assertThat(favoritoBack.getUsuario()).isEqualTo(usuario);

        usuario.removeFavorito(favoritoBack);
        assertThat(usuario.getFavoritos()).doesNotContain(favoritoBack);
        assertThat(favoritoBack.getUsuario()).isNull();

        usuario.favoritos(new HashSet<>(Set.of(favoritoBack)));
        assertThat(usuario.getFavoritos()).containsOnly(favoritoBack);
        assertThat(favoritoBack.getUsuario()).isEqualTo(usuario);

        usuario.setFavoritos(new HashSet<>());
        assertThat(usuario.getFavoritos()).doesNotContain(favoritoBack);
        assertThat(favoritoBack.getUsuario()).isNull();
    }

    @Test
    void historialTest() {
        Usuario usuario = getUsuarioRandomSampleGenerator();
        Historial historialBack = getHistorialRandomSampleGenerator();

        usuario.addHistorial(historialBack);
        assertThat(usuario.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getUsuario()).isEqualTo(usuario);

        usuario.removeHistorial(historialBack);
        assertThat(usuario.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getUsuario()).isNull();

        usuario.historials(new HashSet<>(Set.of(historialBack)));
        assertThat(usuario.getHistorials()).containsOnly(historialBack);
        assertThat(historialBack.getUsuario()).isEqualTo(usuario);

        usuario.setHistorials(new HashSet<>());
        assertThat(usuario.getHistorials()).doesNotContain(historialBack);
        assertThat(historialBack.getUsuario()).isNull();
    }

    @Test
    void cuentaTest() {
        Usuario usuario = getUsuarioRandomSampleGenerator();
        Cuenta cuentaBack = getCuentaRandomSampleGenerator();

        usuario.setCuenta(cuentaBack);
        assertThat(usuario.getCuenta()).isEqualTo(cuentaBack);
        assertThat(cuentaBack.getUsuario()).isEqualTo(usuario);

        usuario.cuenta(null);
        assertThat(usuario.getCuenta()).isNull();
        assertThat(cuentaBack.getUsuario()).isNull();
    }
}
