package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A Favorito.
 */
@Entity
@Table(
    name = "favorito",
    uniqueConstraints = {
        @UniqueConstraint(name = "ux_favorito_usuario_sitio", columnNames = { "usuario_id", "sitio_id" }),
    }
)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Favorito implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "guardado_en", nullable = false)
    private Instant guardadoEn;

    @ManyToOne(optional = false)
    @NotNull
    @JoinColumn(name = "sitio_id")
    @JsonIgnoreProperties(value = { "fotoSitios", "espacios", "tarifas", "favoritos", "resenas" }, allowSetters = true)
    private Sitio sitio;

    @ManyToOne(optional = false)
    @NotNull
    @JoinColumn(name = "usuario_id")
    @JsonIgnoreProperties(value = { "favoritos", "historials", "cuenta" }, allowSetters = true)
    private Usuario usuario;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Favorito id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getGuardadoEn() {
        return this.guardadoEn;
    }

    public Favorito guardadoEn(Instant guardadoEn) {
        this.setGuardadoEn(guardadoEn);
        return this;
    }

    public void setGuardadoEn(Instant guardadoEn) {
        this.guardadoEn = guardadoEn;
    }

    public Sitio getSitio() {
        return this.sitio;
    }

    public void setSitio(Sitio sitio) {
        this.sitio = sitio;
    }

    public Favorito sitio(Sitio sitio) {
        this.setSitio(sitio);
        return this;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Favorito usuario(Usuario usuario) {
        this.setUsuario(usuario);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Favorito)) {
            return false;
        }
        return getId() != null && getId().equals(((Favorito) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Favorito{" +
            "id=" + getId() +
            ", guardadoEn='" + getGuardadoEn() + "'" +
            "}";
    }
}
