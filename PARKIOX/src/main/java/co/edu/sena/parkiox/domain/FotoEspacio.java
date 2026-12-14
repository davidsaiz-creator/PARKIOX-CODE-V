package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A FotoEspacio.
 */
@Entity
@Table(name = "foto_espacio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FotoEspacio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "url_foto", length = 255, nullable = false)
    private String urlFoto;

    @NotNull
    @Column(name = "fecha_subida", nullable = false)
    private Instant fechaSubida;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "fotoEspacios", "reservas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Espacio espacio;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FotoEspacio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlFoto() {
        return this.urlFoto;
    }

    public FotoEspacio urlFoto(String urlFoto) {
        this.setUrlFoto(urlFoto);
        return this;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public Instant getFechaSubida() {
        return this.fechaSubida;
    }

    public FotoEspacio fechaSubida(Instant fechaSubida) {
        this.setFechaSubida(fechaSubida);
        return this;
    }

    public void setFechaSubida(Instant fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public Espacio getEspacio() {
        return this.espacio;
    }

    public void setEspacio(Espacio espacio) {
        this.espacio = espacio;
    }

    public FotoEspacio espacio(Espacio espacio) {
        this.setEspacio(espacio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FotoEspacio)) {
            return false;
        }
        return getId() != null && getId().equals(((FotoEspacio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FotoEspacio{" +
            "id=" + getId() +
            ", urlFoto='" + getUrlFoto() + "'" +
            ", fechaSubida='" + getFechaSubida() + "'" +
            "}";
    }
}


a borrar
