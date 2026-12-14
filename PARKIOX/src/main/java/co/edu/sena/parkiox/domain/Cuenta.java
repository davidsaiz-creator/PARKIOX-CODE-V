package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.TipoDocumento;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Cuenta.
 */
@Entity
@Table(
    name = "cuenta",
    uniqueConstraints = {
        @UniqueConstraint(name = "ux_cuenta_tipo_numero_documento", columnNames = { "tipo_documento", "numero_documento" }),
    }
)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Cuenta implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento", nullable = false)
    private TipoDocumento tipoDocumento;

    @NotNull
    @Size(max = 20)
    @Column(name = "numero_documento", length = 20, nullable = false, unique = true)
    private String numeroDocumento;

    @NotNull
    @Size(max = 255)
    @Column(name = "primer_nombre", length = 255, nullable = false)
    private String primerNombre;

    @Size(max = 255)
    @Column(name = "segundo_nombre", length = 255)
    private String segundoNombre;

    @NotNull
    @Size(max = 255)
    @Column(name = "primer_apellido", length = 255, nullable = false)
    private String primerApellido;

    @Size(max = 255)
    @Column(name = "segundo_apellido", length = 255)
    private String segundoApellido;

    @NotNull
    @Size(max = 20)
    @Column(name = "telefono", length = 20, nullable = false, unique = true)
    private String telefono;

    @Size(max = 255)
    @Column(name = "imagen_perfil", length = 255)
    private String imagenPerfil;

    @JsonIgnoreProperties(value = { "favoritos", "historials", "cuenta" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cuenta")
    @JsonIgnoreProperties(value = { "cuenta", "vehiculo" }, allowSetters = true)
    private Set<CuentaVehiculo> cuentaVehiculos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cuenta")
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Set<Reserva> reservas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Cuenta id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoDocumento getTipoDocumento() {
        return this.tipoDocumento;
    }

    public Cuenta tipoDocumento(TipoDocumento tipoDocumento) {
        this.setTipoDocumento(tipoDocumento);
        return this;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return this.numeroDocumento;
    }

    public Cuenta numeroDocumento(String numeroDocumento) {
        this.setNumeroDocumento(numeroDocumento);
        return this;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getPrimerNombre() {
        return this.primerNombre;
    }

    public Cuenta primerNombre(String primerNombre) {
        this.setPrimerNombre(primerNombre);
        return this;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return this.segundoNombre;
    }

    public Cuenta segundoNombre(String segundoNombre) {
        this.setSegundoNombre(segundoNombre);
        return this;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return this.primerApellido;
    }

    public Cuenta primerApellido(String primerApellido) {
        this.setPrimerApellido(primerApellido);
        return this;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return this.segundoApellido;
    }

    public Cuenta segundoApellido(String segundoApellido) {
        this.setSegundoApellido(segundoApellido);
        return this;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public Cuenta telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getImagenPerfil() {
        return this.imagenPerfil;
    }

    public Cuenta imagenPerfil(String imagenPerfil) {
        this.setImagenPerfil(imagenPerfil);
        return this;
    }

    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Cuenta usuario(Usuario usuario) {
        this.setUsuario(usuario);
        return this;
    }

    public Set<CuentaVehiculo> getCuentaVehiculos() {
        return this.cuentaVehiculos;
    }

    public void setCuentaVehiculos(Set<CuentaVehiculo> cuentaVehiculos) {
        if (this.cuentaVehiculos != null) {
            this.cuentaVehiculos.forEach(i -> i.setCuenta(null));
        }
        if (cuentaVehiculos != null) {
            cuentaVehiculos.forEach(i -> i.setCuenta(this));
        }
        this.cuentaVehiculos = cuentaVehiculos;
    }

    public Cuenta cuentaVehiculos(Set<CuentaVehiculo> cuentaVehiculos) {
        this.setCuentaVehiculos(cuentaVehiculos);
        return this;
    }

    public Cuenta addCuentaVehiculo(CuentaVehiculo cuentaVehiculo) {
        this.cuentaVehiculos.add(cuentaVehiculo);
        cuentaVehiculo.setCuenta(this);
        return this;
    }

    public Cuenta removeCuentaVehiculo(CuentaVehiculo cuentaVehiculo) {
        this.cuentaVehiculos.remove(cuentaVehiculo);
        cuentaVehiculo.setCuenta(null);
        return this;
    }

    public Set<Reserva> getReservas() {
        return this.reservas;
    }

    public void setReservas(Set<Reserva> reservas) {
        if (this.reservas != null) {
            this.reservas.forEach(i -> i.setCuenta(null));
        }
        if (reservas != null) {
            reservas.forEach(i -> i.setCuenta(this));
        }
        this.reservas = reservas;
    }

    public Cuenta reservas(Set<Reserva> reservas) {
        this.setReservas(reservas);
        return this;
    }

    public Cuenta addReserva(Reserva reserva) {
        this.reservas.add(reserva);
        reserva.setCuenta(this);
        return this;
    }

    public Cuenta removeReserva(Reserva reserva) {
        this.reservas.remove(reserva);
        reserva.setCuenta(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cuenta)) {
            return false;
        }
        return getId() != null && getId().equals(((Cuenta) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Cuenta{" +
            "id=" + getId() +
            ", tipoDocumento='" + getTipoDocumento() + "'" +
            ", numeroDocumento='" + getNumeroDocumento() + "'" +
            ", primerNombre='" + getPrimerNombre() + "'" +
            ", segundoNombre='" + getSegundoNombre() + "'" +
            ", primerApellido='" + getPrimerApellido() + "'" +
            ", segundoApellido='" + getSegundoApellido() + "'" +
            ", telefono='" + getTelefono() + "'" +
            ", imagenPerfil='" + getImagenPerfil() + "'" +
            "}";
    }
}
