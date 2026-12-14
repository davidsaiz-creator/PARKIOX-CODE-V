package co.edu.sena.parkiox.domain;

import co.edu.sena.parkiox.domain.enumeration.Rol;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * A Usuario.
 */
@Entity
@Table(name = "usuario")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Usuario implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 254)
    @Column(name = "email", length = 254, nullable = false, unique = true)
    private String email;

    @NotNull
    @Size(max = 60)
    @Column(name = "password", length = 60, nullable = false)
    private String password;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private Rol rol;

    @NotNull
    @Column(name = "fecha_creacion", nullable = false)
    private Instant fechaCreacion;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "usuario")
    @JsonIgnoreProperties(value = { "sitio", "usuario" }, allowSetters = true)
    private Set<Favorito> favoritos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "usuario")
    @JsonIgnoreProperties(value = { "registroEntradaSalida", "reserva", "usuario" }, allowSetters = true)
    private Set<Historial> historials = new HashSet<>();

    @JsonIgnoreProperties(value = { "usuario", "cuentaVehiculos", "reservas" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "usuario")
    private Cuenta cuenta;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Usuario id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return this.email;
    }

    public Usuario email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public Usuario password(String password) {
        this.setPassword(password);
        return this;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Rol getRol() {
        return this.rol;
    }

    public Usuario rol(Rol rol) {
        this.setRol(rol);
        return this;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Usuario fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Set<Favorito> getFavoritos() {
        return this.favoritos;
    }

    public void setFavoritos(Set<Favorito> favoritos) {
        if (this.favoritos != null) {
            this.favoritos.forEach(i -> i.setUsuario(null));
        }
        if (favoritos != null) {
            favoritos.forEach(i -> i.setUsuario(this));
        }
        this.favoritos = favoritos;
    }

    public Usuario favoritos(Set<Favorito> favoritos) {
        this.setFavoritos(favoritos);
        return this;
    }

    public Usuario addFavorito(Favorito favorito) {
        this.favoritos.add(favorito);
        favorito.setUsuario(this);
        return this;
    }

    public Usuario removeFavorito(Favorito favorito) {
        this.favoritos.remove(favorito);
        favorito.setUsuario(null);
        return this;
    }

    public Set<Historial> getHistorials() {
        return this.historials;
    }

    public void setHistorials(Set<Historial> historials) {
        if (this.historials != null) {
            this.historials.forEach(i -> i.setUsuario(null));
        }
        if (historials != null) {
            historials.forEach(i -> i.setUsuario(this));
        }
        this.historials = historials;
    }

    public Usuario historials(Set<Historial> historials) {
        this.setHistorials(historials);
        return this;
    }

    public Usuario addHistorial(Historial historial) {
        this.historials.add(historial);
        historial.setUsuario(this);
        return this;
    }

    public Usuario removeHistorial(Historial historial) {
        this.historials.remove(historial);
        historial.setUsuario(null);
        return this;
    }

    public Cuenta getCuenta() {
        return this.cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        if (this.cuenta != null) {
            this.cuenta.setUsuario(null);
        }
        if (cuenta != null) {
            cuenta.setUsuario(this);
        }
        this.cuenta = cuenta;
    }

    public Usuario cuenta(Cuenta cuenta) {
        this.setCuenta(cuenta);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Usuario)) {
            return false;
        }
        return getId() != null && getId().equals(((Usuario) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Usuario{" +
            "id=" + getId() +
            ", email='" + getEmail() + "'" +
            ", password='" + getPassword() + "'" +
            ", rol='" + getRol() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            "}";
    }
}
