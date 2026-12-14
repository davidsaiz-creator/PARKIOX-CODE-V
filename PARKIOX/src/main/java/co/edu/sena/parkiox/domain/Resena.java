package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A Resena.
 */
@Entity
@Table(name = "resena")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Resena implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Min(value = 1)
    @Max(value = 5)
    @Column(name = "calificacion", nullable = false)
    private Integer calificacion;

    @NotNull
    @Size(max = 500)
    @Column(name = "comentario", length = 500, nullable = false)
    private String comentario;

    @NotNull
    @Column(name = "creado_en", nullable = false)
    private Instant creadoEn;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Reserva reserva;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "fotoSitios", "espacios", "tarifas", "favoritos", "resenas" }, allowSetters = true)
    private Sitio sitio;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Resena id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCalificacion() {
        return this.calificacion;
    }

    public Resena calificacion(Integer calificacion) {
        this.setCalificacion(calificacion);
        return this;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentario() {
        return this.comentario;
    }

    public Resena comentario(String comentario) {
        this.setComentario(comentario);
        return this;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Instant getCreadoEn() {
        return this.creadoEn;
    }

    public Resena creadoEn(Instant creadoEn) {
        this.setCreadoEn(creadoEn);
        return this;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }

    public Reserva getReserva() {
        return this.reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Resena reserva(Reserva reserva) {
        this.setReserva(reserva);
        return this;
    }

    public Sitio getSitio() {
        return this.sitio;
    }

    public void setSitio(Sitio sitio) {
        this.sitio = sitio;
    }

    public Resena sitio(Sitio sitio) {
        this.setSitio(sitio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Resena)) {
            return false;
        }
        return getId() != null && getId().equals(((Resena) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Resena{" +
            "id=" + getId() +
            ", calificacion=" + getCalificacion() +
            ", comentario='" + getComentario() + "'" +
            ", creadoEn='" + getCreadoEn() + "'" +
            "}";
    }
}
