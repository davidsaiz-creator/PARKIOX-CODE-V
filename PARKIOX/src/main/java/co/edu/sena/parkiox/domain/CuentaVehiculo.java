package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CuentaVehiculo.
 */
@Entity
@Table(name = "cuenta_vehiculo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CuentaVehiculo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "color", length = 30, nullable = false)
    private String color;

    @Size(max = 255)
    @Column(name = "url_tarjeta_propiedad", length = 255)
    private String urlTarjetaPropiedad;

    @NotNull
    @Size(max = 255)
    @Column(name = "url_foto", length = 255, nullable = false)
    private String urlFoto;

    @NotNull
    @Column(name = "fecha_registro", nullable = false)
    private Instant fechaRegistro;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "usuario", "cuentaVehiculos", "reservas" }, allowSetters = true)
    private Cuenta cuenta;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuentaVehiculos", "reservas", "registroEntradaSalidas" }, allowSetters = true)
    private Vehiculo vehiculo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CuentaVehiculo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getColor() {
        return this.color;
    }

    public CuentaVehiculo color(String color) {
        this.setColor(color);
        return this;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getUrlTarjetaPropiedad() {
        return this.urlTarjetaPropiedad;
    }

    public CuentaVehiculo urlTarjetaPropiedad(String urlTarjetaPropiedad) {
        this.setUrlTarjetaPropiedad(urlTarjetaPropiedad);
        return this;
    }

    public void setUrlTarjetaPropiedad(String urlTarjetaPropiedad) {
        this.urlTarjetaPropiedad = urlTarjetaPropiedad;
    }

    public String getUrlFoto() {
        return this.urlFoto;
    }

    public CuentaVehiculo urlFoto(String urlFoto) {
        this.setUrlFoto(urlFoto);
        return this;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public Instant getFechaRegistro() {
        return this.fechaRegistro;
    }

    public CuentaVehiculo fechaRegistro(Instant fechaRegistro) {
        this.setFechaRegistro(fechaRegistro);
        return this;
    }

    public void setFechaRegistro(Instant fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Cuenta getCuenta() {
        return this.cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public CuentaVehiculo cuenta(Cuenta cuenta) {
        this.setCuenta(cuenta);
        return this;
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public CuentaVehiculo vehiculo(Vehiculo vehiculo) {
        this.setVehiculo(vehiculo);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CuentaVehiculo)) {
            return false;
        }
        return getId() != null && getId().equals(((CuentaVehiculo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CuentaVehiculo{" +
            "id=" + getId() +
            ", color='" + getColor() + "'" +
            ", urlTarjetaPropiedad='" + getUrlTarjetaPropiedad() + "'" +
            ", urlFoto='" + getUrlFoto() + "'" +
            ", fechaRegistro='" + getFechaRegistro() + "'" +
            "}";
    }
} .
