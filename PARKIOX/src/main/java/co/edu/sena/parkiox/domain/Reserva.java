package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.EstadoReserva;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * A Reserva.
 */
@Entity
@Table(name = "reserva")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Reserva implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "codigo_reserva", length = 50, nullable = false, unique = true)
    private String codigoReserva;

    @NotNull
    @Column(name = "fecha_reserva", nullable = false)
    private Instant fechaReserva;

    @NotNull
    @Column(name = "fecha_inicio", nullable = false)
    private Instant fechaInicio;

    @NotNull
    @Column(name = "fecha_fin", nullable = false)
    private Instant fechaFin;

    @NotNull
    @Column(name = "valor_total", precision = 21, scale = 2, nullable = false)
    private BigDecimal valorTotal;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoReserva estado;

    @Size(max = 255)
    @Column(name = "observaciones", length = 255)
    private String observaciones;

    @Column(name = "fecha_cancelacion")
    private Instant fechaCancelacion;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "reserva")
    @JsonIgnoreProperties(value = { "registroEntradaSalida", "reserva", "usuario" }, allowSetters = true)
    private Set<Historial> historials = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "reserva")
    @JsonIgnoreProperties(value = { "reserva", "sitio" }, allowSetters = true)
    private Set<Resena> resenas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "reserva")
    @JsonIgnoreProperties(value = { "reserva" }, allowSetters = true)
    private Set<Pago> pagos = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "usuario", "cuentaVehiculos", "reservas" }, allowSetters = true)
    private Cuenta cuenta;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuentaVehiculos", "reservas", "registroEntradaSalidas" }, allowSetters = true)
    private Vehiculo vehiculo;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "fotoEspacios", "reservas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Espacio espacio;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Reserva id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoReserva() {
        return this.codigoReserva;
    }

    public Reserva codigoReserva(String codigoReserva) {
        this.setCodigoReserva(codigoReserva);
        return this;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public Instant getFechaReserva() {
        return this.fechaReserva;
    }

    public Reserva fechaReserva(Instant fechaReserva) {
        this.setFechaReserva(fechaReserva);
        return this;
    }

    public void setFechaReserva(Instant fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public Instant getFechaInicio() {
        return this.fechaInicio;
    }

    public Reserva fechaInicio(Instant fechaInicio) {
        this.setFechaInicio(fechaInicio);
        return this;
    }

    public void setFechaInicio(Instant fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Instant getFechaFin() {
        return this.fechaFin;
    }

    public Reserva fechaFin(Instant fechaFin) {
        this.setFechaFin(fechaFin);
        return this;
    }

    public void setFechaFin(Instant fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BigDecimal getValorTotal() {
        return this.valorTotal;
    }

    public Reserva valorTotal(BigDecimal valorTotal) {
        this.setValorTotal(valorTotal);
        return this;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public EstadoReserva getEstado() {
        return this.estado;
    }

    public Reserva estado(EstadoReserva estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Reserva observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Instant getFechaCancelacion() {
        return this.fechaCancelacion;
    }

    public Reserva fechaCancelacion(Instant fechaCancelacion) {
        this.setFechaCancelacion(fechaCancelacion);
        return this;
    }

    public void setFechaCancelacion(Instant fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public Set<Historial> getHistorials() {
        return this.historials;
    }

    public void setHistorials(Set<Historial> historials) {
        if (this.historials != null) {
            this.historials.forEach(i -> i.setReserva(null));
        }
        if (historials != null) {
            historials.forEach(i -> i.setReserva(this));
        }
        this.historials = historials;
    }

    public Reserva historials(Set<Historial> historials) {
        this.setHistorials(historials);
        return this;
    }

    public Reserva addHistorial(Historial historial) {
        this.historials.add(historial);
        historial.setReserva(this);
        return this;
    }

    public Reserva removeHistorial(Historial historial) {
        this.historials.remove(historial);
        historial.setReserva(null);
        return this;
    }

    public Set<Resena> getResenas() {
        return this.resenas;
    }

    public void setResenas(Set<Resena> resenas) {
        if (this.resenas != null) {
            this.resenas.forEach(i -> i.setReserva(null));
        }
        if (resenas != null) {
            resenas.forEach(i -> i.setReserva(this));
        }
        this.resenas = resenas;
    }

    public Reserva resenas(Set<Resena> resenas) {
        this.setResenas(resenas);
        return this;
    }

    public Reserva addResena(Resena resena) {
        this.resenas.add(resena);
        resena.setReserva(this);
        return this;
    }

    public Reserva removeResena(Resena resena) {
        this.resenas.remove(resena);
        resena.setReserva(null);
        return this;
    }

    public Set<Pago> getPagos() {
        return this.pagos;
    }

    public void setPagos(Set<Pago> pagos) {
        if (this.pagos != null) {
            this.pagos.forEach(i -> i.setReserva(null));
        }
        if (pagos != null) {
            pagos.forEach(i -> i.setReserva(this));
        }
        this.pagos = pagos;
    }

    public Reserva pagos(Set<Pago> pagos) {
        this.setPagos(pagos);
        return this;
    }

    public Reserva addPago(Pago pago) {
        this.pagos.add(pago);
        pago.setReserva(this);
        return this;
    }

    public Reserva removePago(Pago pago) {
        this.pagos.remove(pago);
        pago.setReserva(null);
        return this;
    }

    public Cuenta getCuenta() {
        return this.cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public Reserva cuenta(Cuenta cuenta) {
        this.setCuenta(cuenta);
        return this;
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Reserva vehiculo(Vehiculo vehiculo) {
        this.setVehiculo(vehiculo);
        return this;
    }

    public Espacio getEspacio() {
        return this.espacio;
    }

    public void setEspacio(Espacio espacio) {
        this.espacio = espacio;
    }

    public Reserva espacio(Espacio espacio) {
        this.setEspacio(espacio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Reserva)) {
            return false;
        }
        return getId() != null && getId().equals(((Reserva) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Reserva{" +
            "id=" + getId() +
            ", codigoReserva='" + getCodigoReserva() + "'" +
            ", fechaReserva='" + getFechaReserva() + "'" +
            ", fechaInicio='" + getFechaInicio() + "'" +
            ", fechaFin='" + getFechaFin() + "'" +
            ", valorTotal=" + getValorTotal() +
            ", estado='" + getEstado() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            ", fechaCancelacion='" + getFechaCancelacion() + "'" +
            "}";
    }
}
