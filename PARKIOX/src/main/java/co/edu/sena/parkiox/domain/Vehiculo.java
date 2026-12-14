package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.TipoVehiculo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Vehiculo.
 */
@Entity
@Table(name = "vehiculo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Vehiculo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 10)
    @Column(name = "placa", length = 10, nullable = false, unique = true)
    private String placa;

    @NotNull
    @Size(max = 100)
    @Column(name = "marca", length = 100, nullable = false)
    private String marca;

    @NotNull
    @Size(max = 100)
    @Column(name = "modelo", length = 100, nullable = false)
    private String modelo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_vehiculo", nullable = false)
    private TipoVehiculo tipoVehiculo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "vehiculo")
    @JsonIgnoreProperties(value = { "cuenta", "vehiculo" }, allowSetters = true)
    private Set<CuentaVehiculo> cuentaVehiculos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "vehiculo")
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Set<Reserva> reservas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "vehiculo")
    @JsonIgnoreProperties(value = { "historials", "espacio", "tarifa", "vehiculo" }, allowSetters = true)
    private Set<RegistroEntradaSalida> registroEntradaSalidas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Vehiculo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return this.placa;
    }

    public Vehiculo placa(String placa) {
        this.setPlaca(placa);
        return this;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return this.marca;
    }

    public Vehiculo marca(String marca) {
        this.setMarca(marca);
        return this;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public Vehiculo modelo(String modelo) {
        this.setModelo(modelo);
        return this;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public TipoVehiculo getTipoVehiculo() {
        return this.tipoVehiculo;
    }

    public Vehiculo tipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.setTipoVehiculo(tipoVehiculo);
        return this;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public Set<CuentaVehiculo> getCuentaVehiculos() {
        return this.cuentaVehiculos;
    }

    public void setCuentaVehiculos(Set<CuentaVehiculo> cuentaVehiculos) {
        if (this.cuentaVehiculos != null) {
            this.cuentaVehiculos.forEach(i -> i.setVehiculo(null));
        }
        if (cuentaVehiculos != null) {
            cuentaVehiculos.forEach(i -> i.setVehiculo(this));
        }
        this.cuentaVehiculos = cuentaVehiculos;
    }

    public Vehiculo cuentaVehiculos(Set<CuentaVehiculo> cuentaVehiculos) {
        this.setCuentaVehiculos(cuentaVehiculos);
        return this;
    }

    public Vehiculo addCuentaVehiculo(CuentaVehiculo cuentaVehiculo) {
        this.cuentaVehiculos.add(cuentaVehiculo);
        cuentaVehiculo.setVehiculo(this);
        return this;
    }

    public Vehiculo removeCuentaVehiculo(CuentaVehiculo cuentaVehiculo) {
        this.cuentaVehiculos.remove(cuentaVehiculo);
        cuentaVehiculo.setVehiculo(null);
        return this;
    }

    public Set<Reserva> getReservas() {
        return this.reservas;
    }

    public void setReservas(Set<Reserva> reservas) {
        if (this.reservas != null) {
            this.reservas.forEach(i -> i.setVehiculo(null));
        }
        if (reservas != null) {
            reservas.forEach(i -> i.setVehiculo(this));
        }
        this.reservas = reservas;
    }

    public Vehiculo reservas(Set<Reserva> reservas) {
        this.setReservas(reservas);
        return this;
    }

    public Vehiculo addReserva(Reserva reserva) {
        this.reservas.add(reserva);
        reserva.setVehiculo(this);
        return this;
    }

    public Vehiculo removeReserva(Reserva reserva) {
        this.reservas.remove(reserva);
        reserva.setVehiculo(null);
        return this;
    }

    public Set<RegistroEntradaSalida> getRegistroEntradaSalidas() {
        return this.registroEntradaSalidas;
    }

    public void setRegistroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        if (this.registroEntradaSalidas != null) {
            this.registroEntradaSalidas.forEach(i -> i.setVehiculo(null));
        }
        if (registroEntradaSalidas != null) {
            registroEntradaSalidas.forEach(i -> i.setVehiculo(this));
        }
        this.registroEntradaSalidas = registroEntradaSalidas;
    }

    public Vehiculo registroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        this.setRegistroEntradaSalidas(registroEntradaSalidas);
        return this;
    }

    public Vehiculo addRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.add(registroEntradaSalida);
        registroEntradaSalida.setVehiculo(this);
        return this;
    }

    public Vehiculo removeRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.remove(registroEntradaSalida);
        registroEntradaSalida.setVehiculo(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehiculo)) {
            return false;
        }
        return getId() != null && getId().equals(((Vehiculo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Vehiculo{" +
            "id=" + getId() +
            ", placa='" + getPlaca() + "'" +
            ", marca='" + getMarca() + "'" +
            ", modelo='" + getModelo() + "'" +
            ", tipoVehiculo='" + getTipoVehiculo() + "'" +
            "}";
    }
}
