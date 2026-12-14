package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.TipoVehiculo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * A Espacio.
 */
@Entity
@Table(name = "espacio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Espacio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 20)
    @Column(name = "numero", length = 20, nullable = false)
    private String numero;

    @Column(name = "largo", precision = 21, scale = 2)
    private BigDecimal largo;

    @Column(name = "ancho", precision = 21, scale = 2)
    private BigDecimal ancho;

    @Column(name = "altura_maxima", precision = 21, scale = 2)
    private BigDecimal alturaMaxima;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_vehiculo", nullable = false)
    private TipoVehiculo tipoVehiculo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "espacio")
    @JsonIgnoreProperties(value = { "espacio" }, allowSetters = true)
    private Set<FotoEspacio> fotoEspacios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "espacio")
    @JsonIgnoreProperties(value = { "historials", "resenas", "pagos", "cuenta", "vehiculo", "espacio" }, allowSetters = true)
    private Set<Reserva> reservas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "espacio")
    @JsonIgnoreProperties(value = { "historials", "espacio", "tarifa", "vehiculo" }, allowSetters = true)
    private Set<RegistroEntradaSalida> registroEntradaSalidas = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "fotoSitios", "espacios", "tarifas", "favoritos", "resenas" }, allowSetters = true)
    private Sitio sitio;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Espacio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return this.numero;
    }

    public Espacio numero(String numero) {
        this.setNumero(numero);
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public BigDecimal getLargo() {
        return this.largo;
    }

    public Espacio largo(BigDecimal largo) {
        this.setLargo(largo);
        return this;
    }

    public void setLargo(BigDecimal largo) {
        this.largo = largo;
    }

    public BigDecimal getAncho() {
        return this.ancho;
    }

    public Espacio ancho(BigDecimal ancho) {
        this.setAncho(ancho);
        return this;
    }

    public void setAncho(BigDecimal ancho) {
        this.ancho = ancho;
    }

    public BigDecimal getAlturaMaxima() {
        return this.alturaMaxima;
    }

    public Espacio alturaMaxima(BigDecimal alturaMaxima) {
        this.setAlturaMaxima(alturaMaxima);
        return this;
    }

    public void setAlturaMaxima(BigDecimal alturaMaxima) {
        this.alturaMaxima = alturaMaxima;
    }

    public TipoVehiculo getTipoVehiculo() {
        return this.tipoVehiculo;
    }

    public Espacio tipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.setTipoVehiculo(tipoVehiculo);
        return this;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public Set<FotoEspacio> getFotoEspacios() {
        return this.fotoEspacios;
    }

    public void setFotoEspacios(Set<FotoEspacio> fotoEspacios) {
        if (this.fotoEspacios != null) {
            this.fotoEspacios.forEach(i -> i.setEspacio(null));
        }
        if (fotoEspacios != null) {
            fotoEspacios.forEach(i -> i.setEspacio(this));
        }
        this.fotoEspacios = fotoEspacios;
    }

    public Espacio fotoEspacios(Set<FotoEspacio> fotoEspacios) {
        this.setFotoEspacios(fotoEspacios);
        return this;
    }

    public Espacio addFotoEspacio(FotoEspacio fotoEspacio) {
        this.fotoEspacios.add(fotoEspacio);
        fotoEspacio.setEspacio(this);
        return this;
    }

    public Espacio removeFotoEspacio(FotoEspacio fotoEspacio) {
        this.fotoEspacios.remove(fotoEspacio);
        fotoEspacio.setEspacio(null);
        return this;
    }

    public Set<Reserva> getReservas() {
        return this.reservas;
    }

    public void setReservas(Set<Reserva> reservas) {
        if (this.reservas != null) {
            this.reservas.forEach(i -> i.setEspacio(null));
        }
        if (reservas != null) {
            reservas.forEach(i -> i.setEspacio(this));
        }
        this.reservas = reservas;
    }

    public Espacio reservas(Set<Reserva> reservas) {
        this.setReservas(reservas);
        return this;
    }

    public Espacio addReserva(Reserva reserva) {
        this.reservas.add(reserva);
        reserva.setEspacio(this);
        return this;
    }

    public Espacio removeReserva(Reserva reserva) {
        this.reservas.remove(reserva);
        reserva.setEspacio(null);
        return this;
    }

    public Set<RegistroEntradaSalida> getRegistroEntradaSalidas() {
        return this.registroEntradaSalidas;
    }

    public void setRegistroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        if (this.registroEntradaSalidas != null) {
            this.registroEntradaSalidas.forEach(i -> i.setEspacio(null));
        }
        if (registroEntradaSalidas != null) {
            registroEntradaSalidas.forEach(i -> i.setEspacio(this));
        }
        this.registroEntradaSalidas = registroEntradaSalidas;
    }

    public Espacio registroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        this.setRegistroEntradaSalidas(registroEntradaSalidas);
        return this;
    }

    public Espacio addRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.add(registroEntradaSalida);
        registroEntradaSalida.setEspacio(this);
        return this;
    }

    public Espacio removeRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.remove(registroEntradaSalida);
        registroEntradaSalida.setEspacio(null);
        return this;
    }

    public Sitio getSitio() {
        return this.sitio;
    }

    public void setSitio(Sitio sitio) {
        this.sitio = sitio;
    }

    public Espacio sitio(Sitio sitio) {
        this.setSitio(sitio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Espacio)) {
            return false;
        }
        return getId() != null && getId().equals(((Espacio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Espacio{" +
            "id=" + getId() +
            ", numero='" + getNumero() + "'" +
            ", largo=" + getLargo() +
            ", ancho=" + getAncho() +
            ", alturaMaxima=" + getAlturaMaxima() +
            ", tipoVehiculo='" + getTipoVehiculo() + "'" +
            "}";
    }
}
