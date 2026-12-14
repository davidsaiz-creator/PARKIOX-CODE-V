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
 * A Tarifa.
 */
@Entity
@Table(name = "tarifa")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tarifa implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "nombre_tarifa", length = 50, nullable = false)
    private String nombreTarifa;

    @Size(max = 255)
    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @NotNull
    @Column(name = "valor", precision = 21, scale = 2, nullable = false)
    private BigDecimal valor;

    @NotNull
    @Size(max = 20)
    @Column(name = "estado", length = 20, nullable = false)
    private String estado;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_vehiculo", nullable = false)
    private TipoVehiculo tipoVehiculo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tarifa")
    @JsonIgnoreProperties(value = { "tarifa" }, allowSetters = true)
    private Set<HorarioTarifa> horarioTarifas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tarifa")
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

    public Tarifa id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreTarifa() {
        return this.nombreTarifa;
    }

    public Tarifa nombreTarifa(String nombreTarifa) {
        this.setNombreTarifa(nombreTarifa);
        return this;
    }

    public void setNombreTarifa(String nombreTarifa) {
        this.nombreTarifa = nombreTarifa;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Tarifa descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getValor() {
        return this.valor;
    }

    public Tarifa valor(BigDecimal valor) {
        this.setValor(valor);
        return this;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getEstado() {
        return this.estado;
    }

    public Tarifa estado(String estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public TipoVehiculo getTipoVehiculo() {
        return this.tipoVehiculo;
    }

    public Tarifa tipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.setTipoVehiculo(tipoVehiculo);
        return this;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public Set<HorarioTarifa> getHorarioTarifas() {
        return this.horarioTarifas;
    }

    public void setHorarioTarifas(Set<HorarioTarifa> horarioTarifas) {
        if (this.horarioTarifas != null) {
            this.horarioTarifas.forEach(i -> i.setTarifa(null));
        }
        if (horarioTarifas != null) {
            horarioTarifas.forEach(i -> i.setTarifa(this));
        }
        this.horarioTarifas = horarioTarifas;
    }

    public Tarifa horarioTarifas(Set<HorarioTarifa> horarioTarifas) {
        this.setHorarioTarifas(horarioTarifas);
        return this;
    }

    public Tarifa addHorarioTarifa(HorarioTarifa horarioTarifa) {
        this.horarioTarifas.add(horarioTarifa);
        horarioTarifa.setTarifa(this);
        return this;
    }

    public Tarifa removeHorarioTarifa(HorarioTarifa horarioTarifa) {
        this.horarioTarifas.remove(horarioTarifa);
        horarioTarifa.setTarifa(null);
        return this;
    }

    public Set<RegistroEntradaSalida> getRegistroEntradaSalidas() {
        return this.registroEntradaSalidas;
    }

    public void setRegistroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        if (this.registroEntradaSalidas != null) {
            this.registroEntradaSalidas.forEach(i -> i.setTarifa(null));
        }
        if (registroEntradaSalidas != null) {
            registroEntradaSalidas.forEach(i -> i.setTarifa(this));
        }
        this.registroEntradaSalidas = registroEntradaSalidas;
    }

    public Tarifa registroEntradaSalidas(Set<RegistroEntradaSalida> registroEntradaSalidas) {
        this.setRegistroEntradaSalidas(registroEntradaSalidas);
        return this;
    }

    public Tarifa addRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.add(registroEntradaSalida);
        registroEntradaSalida.setTarifa(this);
        return this;
    }

    public Tarifa removeRegistroEntradaSalida(RegistroEntradaSalida registroEntradaSalida) {
        this.registroEntradaSalidas.remove(registroEntradaSalida);
        registroEntradaSalida.setTarifa(null);
        return this;
    }

    public Sitio getSitio() {
        return this.sitio;
    }

    public void setSitio(Sitio sitio) {
        this.sitio = sitio;
    }

    public Tarifa sitio(Sitio sitio) {
        this.setSitio(sitio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tarifa)) {
            return false;
        }
        return getId() != null && getId().equals(((Tarifa) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tarifa{" +
            "id=" + getId() +
            ", nombreTarifa='" + getNombreTarifa() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", valor=" + getValor() +
            ", estado='" + getEstado() + "'" +
            ", tipoVehiculo='" + getTipoVehiculo() + "'" +
            "}";
    }
}
