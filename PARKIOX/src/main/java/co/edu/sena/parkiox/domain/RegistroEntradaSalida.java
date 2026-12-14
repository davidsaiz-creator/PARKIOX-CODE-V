package co.edu.sena.parkiox.domain;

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
 * A RegistroEntradaSalida.
 */
@Entity
@Table(name = "registro_entrada_salida")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RegistroEntradaSalida implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_hora_entrada", nullable = false)
    private Instant fechaHoraEntrada;

    @NotNull
    @Column(name = "fecha_hora_salida", nullable = false)
    private Instant fechaHoraSalida;

    @NotNull
    @Column(name = "monto_cobrado", precision = 21, scale = 2, nullable = false)
    private BigDecimal montoCobrado;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "registroEntradaSalida")
    @JsonIgnoreProperties(value = { "registroEntradaSalida", "reserva", "usuario" }, allowSetters = true)
    private Set<Historial> historials = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "fotoEspacios", "reservas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Espacio espacio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "horarioTarifas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Tarifa tarifa;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuentaVehiculos", "reservas", "registroEntradaSalidas" }, allowSetters = true)
    private Vehiculo vehiculo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RegistroEntradaSalida id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaHoraEntrada() {
        return this.fechaHoraEntrada;
    }

    public RegistroEntradaSalida fechaHoraEntrada(Instant fechaHoraEntrada) {
        this.setFechaHoraEntrada(fechaHoraEntrada);
        return this;
    }

    public void setFechaHoraEntrada(Instant fechaHoraEntrada) {
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    public Instant getFechaHoraSalida() {
        return this.fechaHoraSalida;
    }

    public RegistroEntradaSalida fechaHoraSalida(Instant fechaHoraSalida) {
        this.setFechaHoraSalida(fechaHoraSalida);
        return this;
    }

    public void setFechaHoraSalida(Instant fechaHoraSalida) {
        this.fechaHoraSalida = fechaHoraSalida;
    }

    public BigDecimal getMontoCobrado() {
        return this.montoCobrado;
    }

    public RegistroEntradaSalida montoCobrado(BigDecimal montoCobrado) {
        this.setMontoCobrado(montoCobrado);
        return this;
    }

    public void setMontoCobrado(BigDecimal montoCobrado) {
        this.montoCobrado = montoCobrado;
    }

    public Set<Historial> getHistorials() {
        return this.historials;
    }

    public void setHistorials(Set<Historial> historials) {
        if (this.historials != null) {
            this.historials.forEach(i -> i.setRegistroEntradaSalida(null));
        }
        if (historials != null) {
            historials.forEach(i -> i.setRegistroEntradaSalida(this));
        }
        this.historials = historials;
    }

    public RegistroEntradaSalida historials(Set<Historial> historials) {
        this.setHistorials(historials);
        return this;
    }

    public RegistroEntradaSalida addHistorial(Historial historial) {
        this.historials.add(historial);
        historial.setRegistroEntradaSalida(this);
        return this;
    }

    public RegistroEntradaSalida removeHistorial(Historial historial) {
        this.historials.remove(historial);
        historial.setRegistroEntradaSalida(null);
        return this;
    }

    public Espacio getEspacio() {
        return this.espacio;
    }

    public void setEspacio(Espacio espacio) {
        this.espacio = espacio;
    }

    public RegistroEntradaSalida espacio(Espacio espacio) {
        this.setEspacio(espacio);
        return this;
    }

    public Tarifa getTarifa() {
        return this.tarifa;
    }

    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

    public RegistroEntradaSalida tarifa(Tarifa tarifa) {
        this.setTarifa(tarifa);
        return this;
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public RegistroEntradaSalida vehiculo(Vehiculo vehiculo) {
        this.setVehiculo(vehiculo);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RegistroEntradaSalida)) {
            return false;
        }
        return getId() != null && getId().equals(((RegistroEntradaSalida) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RegistroEntradaSalida{" +
            "id=" + getId() +
            ", fechaHoraEntrada='" + getFechaHoraEntrada() + "'" +
            ", fechaHoraSalida='" + getFechaHoraSalida() + "'" +
            ", montoCobrado=" + getMontoCobrado() +
            "}";
    }
}
