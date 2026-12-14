package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A Historial.
 */
@Entity
@Table(name = "historial")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Historial implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "creado_en", nullable = false)
    private Instant creadoEn;

    @NotNull
    @Column(name = "entrada_real", nullable = false)
    private Instant entradaReal;

    @NotNull
    @Column(name = "salida_real", nullable = false)
    private Instant salidaReal;

    @Size(max = 50)
    @Column(name = "metodo_acceso", length = 50)
    private String metodoAcceso;

    @Size(max = 500)
    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "historials", "espacio", "tarifa", "vehiculo" }, allowSetters = true)
    private RegistroEntradaSalida registroEntradaSalida;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Reserva reserva;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "favoritos", "historials", "cuenta" }, allowSetters = true)
    private Usuario usuario;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Historial id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getCreadoEn() {
        return this.creadoEn;
    }

    public Historial creadoEn(Instant creadoEn) {
        this.setCreadoEn(creadoEn);
        return this;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }

    public Instant getEntradaReal() {
        return this.entradaReal;
    }

    public Historial entradaReal(Instant entradaReal) {
        this.setEntradaReal(entradaReal);
        return this;
    }

    public void setEntradaReal(Instant entradaReal) {
        this.entradaReal = entradaReal;
    }

    public Instant getSalidaReal() {
        return this.salidaReal;
    }

    public Historial salidaReal(Instant salidaReal) {
        this.setSalidaReal(salidaReal);
        return this;
    }

    public void setSalidaReal(Instant salidaReal) {
        this.salidaReal = salidaReal;
    }

    public String getMetodoAcceso() {
        return this.metodoAcceso;
    }

    public Historial metodoAcceso(String metodoAcceso) {
        this.setMetodoAcceso(metodoAcceso);
        return this;
    }

    public void setMetodoAcceso(String metodoAcceso) {
        this.metodoAcceso = metodoAcceso;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Historial observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public RegistroEntradaSalida getRegistroEntradaSalida() {
        return this.registroEntradaSalida;
    }

    public void setRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalida = registroEntradaSalida;
    }

    public Historial registroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.setRegistroEntradaSalida(registroEntradaSalida);
        return this;
    }

    public Reserva getReserva() {
        return this.reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Historial reserva(Reserva reserva) {
        this.setReserva(reserva);
        return this;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Historial usuario(Usuario usuario) {
        this.setUsuario(usuario);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Historial)) {
            return false;
        }
        return getId() != null && getId().equals(((Historial) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Historial{" +
            "id=" + getId() +
            ", creadoEn='" + getCreadoEn() + "'" +
            ", entradaReal='" + getEntradaReal() + "'" +
            ", salidaReal='" + getSalidaReal() + "'" +
            ", metodoAcceso='" + getMetodoAcceso() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            "}";
    }
} .
