package co.edu.sena.parkiox.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

/**
 * A Sitio.
 */
@Entity
@Table(name = "sitio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Sitio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @NotNull
    @Size(max = 200)
    @Column(name = "direccion", length = 200, nullable = false)
    private String direccion;

    @NotNull
    @Size(max = 20)
    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    @NotNull
    @Column(name = "horario_apertura", nullable = false)
    private LocalTime horarioApertura;

    @NotNull
    @Column(name = "horario_cierre", nullable = false)
    private LocalTime horarioCierre;

    @Size(max = 500)
    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @NotNull
    @Size(max = 255)
    @Column(name = "url_certificado_ctl", length = 255, nullable = false)
    private String urlCertificadoCtl;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "sitio" }, allowSetters = true)
    private Set<FotoSitio> fotoSitios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "fotoEspacios", "reservas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Set<Espacio> espacios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "horarioTarifas", "registroEntradaSalidas", "sitio" }, allowSetters = true)
    private Set<Tarifa> tarifas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "sitio", "usuario" }, allowSetters = true)
    private Set<Favorito> favoritos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "reserva", "sitio" }, allowSetters = true)
    private Set<Resena> resenas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Sitio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Sitio nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public Sitio direccion(String direccion) {
        this.setDireccion(direccion);
        return this;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public Sitio telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalTime getHorarioApertura() {
        return this.horarioApertura;
    }

    public Sitio horarioApertura(LocalTime horarioApertura) {
        this.setHorarioApertura(horarioApertura);
        return this;
    }

    public void setHorarioApertura(LocalTime horarioApertura) {
        this.horarioApertura = horarioApertura;
    }

    public LocalTime getHorarioCierre() {
        return this.horarioCierre;
    }

    public Sitio horarioCierre(LocalTime horarioCierre) {
        this.setHorarioCierre(horarioCierre);
        return this;
    }

    public void setHorarioCierre(LocalTime horarioCierre) {
        this.horarioCierre = horarioCierre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Sitio descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrlCertificadoCtl() {
        return this.urlCertificadoCtl;
    }

    public Sitio urlCertificadoCtl(String urlCertificadoCtl) {
        this.setUrlCertificadoCtl(urlCertificadoCtl);
        return this;
    }

    public void setUrlCertificadoCtl(String urlCertificadoCtl) {
        this.urlCertificadoCtl = urlCertificadoCtl;
    }

    public Set<FotoSitio> getFotoSitios() {
        return this.fotoSitios;
    }

    public void setFotoSitios(Set<FotoSitio> fotoSitios) {
        if (this.fotoSitios != null) {
            this.fotoSitios.forEach(i -> i.setSitio(null));
        }
        if (fotoSitios != null) {
            fotoSitios.forEach(i -> i.setSitio(this));
        }
        this.fotoSitios = fotoSitios;
    }

    public Sitio fotoSitios(Set<FotoSitio> fotoSitios) {
        this.setFotoSitios(fotoSitios);
        return this;
    }

    public Sitio addFotoSitio(FotoSitio fotoSitio) {
        this.fotoSitios.add(fotoSitio);
        fotoSitio.setSitio(this);
        return this;
    }

    public Sitio removeFotoSitio(FotoSitio fotoSitio) {
        this.fotoSitios.remove(fotoSitio);
        fotoSitio.setSitio(null);
        return this;
    }

    public Set<Espacio> getEspacios() {
        return this.espacios;
    }

    public void setEspacios(Set<Espacio> espacios) {
        if (this.espacios != null) {
            this.espacios.forEach(i -> i.setSitio(null));
        }
        if (espacios != null) {
            espacios.forEach(i -> i.setSitio(this));
        }
        this.espacios = espacios;
    }

    public Sitio espacios(Set<Espacio> espacios) {
        this.setEspacios(espacios);
        return this;
    }

    public Sitio addEspacio(Espacio espacio) {
        this.espacios.add(espacio);
        espacio.setSitio(this);
        return this;
    }

    public Sitio removeEspacio(Espacio espacio) {
        this.espacios.remove(espacio);
        espacio.setSitio(null);
        return this;
    }

    public Set<Tarifa> getTarifas() {
        return this.tarifas;
    }

    public void setTarifas(Set<Tarifa> tarifas) {
        if (this.tarifas != null) {
            this.tarifas.forEach(i -> i.setSitio(null));
        }
        if (tarifas != null) {
            tarifas.forEach(i -> i.setSitio(this));
        }
        this.tarifas = tarifas;
    }

    public Sitio tarifas(Set<Tarifa> tarifas) {
        this.setTarifas(tarifas);
        return this;
    }

    public Sitio addTarifa(Tarifa tarifa) {
        this.tarifas.add(tarifa);
        tarifa.setSitio(this);
        return this;
    }

    public Sitio removeTarifa(Tarifa tarifa) {
        this.tarifas.remove(tarifa);
        tarifa.setSitio(null);
        return this;
    }

    public Set<Favorito> getFavoritos() {
        return this.favoritos;
    }

    public void setFavoritos(Set<Favorito> favoritos) {
        if (this.favoritos != null) {
            this.favoritos.forEach(i -> i.setSitio(null));
        }
        if (favoritos != null) {
            favoritos.forEach(i -> i.setSitio(this));
        }
        this.favoritos = favoritos;
    }

    public Sitio favoritos(Set<Favorito> favoritos) {
        this.setFavoritos(favoritos);
        return this;
    }

    public Sitio addFavorito(Favorito favorito) {
        this.favoritos.add(favorito);
        favorito.setSitio(this);
        return this;
    }

    public Sitio removeFavorito(Favorito favorito) {
        this.favoritos.remove(favorito);
        favorito.setSitio(null);
        return this;
    }

    public Set<Resena> getResenas() {
        return this.resenas;
    }

    public void setResenas(Set<Resena> resenas) {
        if (this.resenas != null) {
            this.resenas.forEach(i -> i.setSitio(null));
        }
        if (resenas != null) {
            resenas.forEach(i -> i.setSitio(this));
        }
        this.resenas = resenas;
    }

    public Sitio resenas(Set<Resena> resenas) {
        this.setResenas(resenas);
        return this;
    }

    public Sitio addResena(Resena resena) {
        this.resenas.add(resena);
        resena.setSitio(this);
        return this;
    }

    public Sitio removeResena(Resena resena) {
        this.resenas.remove(resena);
        resena.setSitio(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sitio)) {
            return false;
        }
        return getId() != null && getId().equals(((Sitio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Sitio{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", direccion='" + getDireccion() + "'" +
            ", telefono='" + getTelefono() + "'" +
            ", horarioApertura='" + getHorarioApertura() + "'" +
            ", horarioCierre='" + getHorarioCierre() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", urlCertificadoCtl='" + getUrlCertificadoCtl() + "'" +
            "}";
    }
}
