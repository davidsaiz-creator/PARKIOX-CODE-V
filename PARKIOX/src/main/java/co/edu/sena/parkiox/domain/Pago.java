package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.EstadoPago;
import co.edu.sena.parkiox.domain.enumeration.MetodoPago;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * A Pago.
 */
@Entity
@Table(name = "pago")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Pago implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "monto", precision = 21, scale = 2, nullable = false)
    private BigDecimal monto;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", nullable = false)
    private EstadoPago estadoPago;

    @NotNull
    @Size(max = 100)
    @Column(name = "referencia_externa", length = 100, nullable = false)
    private String referenciaExterna;

    @NotNull
    @Column(name = "fecha_de_creacion", nullable = false)
    private Instant fechaDeCreacion;

    @NotNull
    @Column(name = "procesado_en", nullable = false)
    private Instant procesadoEn;

    @Size(max = 255)
    @Column(name = "comprobante_url", length = 255)
    private String comprobanteUrl;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Reserva reserva;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Pago id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMonto() {
        return this.monto;
    }

    public Pago monto(BigDecimal monto) {
        this.setMonto(monto);
        return this;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public MetodoPago getMetodoPago() {
        return this.metodoPago;
    }

    public Pago metodoPago(MetodoPago metodoPago) {
        this.setMetodoPago(metodoPago);
        return this;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoPago getEstadoPago() {
        return this.estadoPago;
    }

    public Pago estadoPago(EstadoPago estadoPago) {
        this.setEstadoPago(estadoPago);
        return this;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getReferenciaExterna() {
        return this.referenciaExterna;
    }

    public Pago referenciaExterna(String referenciaExterna) {
        this.setReferenciaExterna(referenciaExterna);
        return this;
    }

    public void setReferenciaExterna(String referenciaExterna) {
        this.referenciaExterna = referenciaExterna;
    }

    public Instant getFechaDeCreacion() {
        return this.fechaDeCreacion;
    }

    public Pago fechaDeCreacion(Instant fechaDeCreacion) {
        this.setFechaDeCreacion(fechaDeCreacion);
        return this;
    }

    public void setFechaDeCreacion(Instant fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    public Instant getProcesadoEn() {
        return this.procesadoEn;
    }

    public Pago procesadoEn(Instant procesadoEn) {
        this.setProcesadoEn(procesadoEn);
        return this;
    }

    public void setProcesadoEn(Instant procesadoEn) {
        this.procesadoEn = procesadoEn;
    }

    public String getComprobanteUrl() {
        return this.comprobanteUrl;
    }

    public Pago comprobanteUrl(String comprobanteUrl) {
        this.setComprobanteUrl(comprobanteUrl);
        return this;
    }

    public void setComprobanteUrl(String comprobanteUrl) {
        this.comprobanteUrl = comprobanteUrl;
    }

    public Reserva getReserva() {
        return this.reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Pago reserva(Reserva reserva) {
        this.setReserva(reserva);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pago)) {
            return false;
        }
        return getId() != null && getId().equals(((Pago) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Pago{" +
            "id=" + getId() +
            ", monto=" + getMonto() +
            ", metodoPago='" + getMetodoPago() + "'" +
            ", estadoPago='" + getEstadoPago() + "'" +
            ", referenciaExterna='" + getReferenciaExterna() + "'" +
            ", fechaDeCreacion='" + getFechaDeCreacion() + "'" +
            ", procesadoEn='" + getProcesadoEn() + "'" +
            ", comprobanteUrl='" + getComprobanteUrl() + "'" +
            "}";
    }
}
