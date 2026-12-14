package co.edu.sena.parkiox.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link co.edu.sena.parkiox.domain.Sitio} entity. This class is used
 * in {@link co.edu.sena.parkiox.web.rest.SitioResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /sitios?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SitioCriteria implements Serializable, Criteria {

    /**
     * Class for filtering LocalTime
     */
    public static class LocalTimeFilter extends RangeFilter<LocalTime> {

        public LocalTimeFilter() {}

        public LocalTimeFilter(LocalTimeFilter filter) {
            super(filter);
        }

        @Override
        public LocalTimeFilter copy() {
            return new LocalTimeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter nombre;

    private StringFilter direccion;

    private StringFilter telefono;

    private LocalTimeFilter horarioApertura;

    private LocalTimeFilter horarioCierre;

    private StringFilter descripcion;

    private StringFilter urlCertificadoCtl;

    private LongFilter fotoSitioId;

    private LongFilter espacioId;

    private LongFilter tarifaId;

    private LongFilter favoritoId;

    private LongFilter resenaId;

    private Boolean distinct;

    public SitioCriteria() {}

    public SitioCriteria(SitioCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.nombre = other.optionalNombre().map(StringFilter::copy).orElse(null);
        this.direccion = other.optionalDireccion().map(StringFilter::copy).orElse(null);
        this.telefono = other.optionalTelefono().map(StringFilter::copy).orElse(null);
        this.horarioApertura = other.optionalHorarioApertura().map(LocalTimeFilter::copy).orElse(null);
        this.horarioCierre = other.optionalHorarioCierre().map(LocalTimeFilter::copy).orElse(null);
        this.descripcion = other.optionalDescripcion().map(StringFilter::copy).orElse(null);
        this.urlCertificadoCtl = other.optionalUrlCertificadoCtl().map(StringFilter::copy).orElse(null);
        this.fotoSitioId = other.optionalFotoSitioId().map(LongFilter::copy).orElse(null);
        this.espacioId = other.optionalEspacioId().map(LongFilter::copy).orElse(null);
        this.tarifaId = other.optionalTarifaId().map(LongFilter::copy).orElse(null);
        this.favoritoId = other.optionalFavoritoId().map(LongFilter::copy).orElse(null);
        this.resenaId = other.optionalResenaId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SitioCriteria copy() {
        return new SitioCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNombre() {
        return nombre;
    }

    public Optional<StringFilter> optionalNombre() {
        return Optional.ofNullable(nombre);
    }

    public StringFilter nombre() {
        if (nombre == null) {
            setNombre(new StringFilter());
        }
        return nombre;
    }

    public void setNombre(StringFilter nombre) {
        this.nombre = nombre;
    }

    public StringFilter getDireccion() {
        return direccion;
    }

    public Optional<StringFilter> optionalDireccion() {
        return Optional.ofNullable(direccion);
    }

    public StringFilter direccion() {
        if (direccion == null) {
            setDireccion(new StringFilter());
        }
        return direccion;
    }

    public void setDireccion(StringFilter direccion) {
        this.direccion = direccion;
    }

    public StringFilter getTelefono() {
        return telefono;
    }

    public Optional<StringFilter> optionalTelefono() {
        return Optional.ofNullable(telefono);
    }

    public StringFilter telefono() {
        if (telefono == null) {
            setTelefono(new StringFilter());
        }
        return telefono;
    }

    public void setTelefono(StringFilter telefono) {
        this.telefono = telefono;
    }

    public LocalTimeFilter getHorarioApertura() {
        return horarioApertura;
    }

    public Optional<LocalTimeFilter> optionalHorarioApertura() {
        return Optional.ofNullable(horarioApertura);
    }

    public LocalTimeFilter horarioApertura() {
        if (horarioApertura == null) {
            setHorarioApertura(new LocalTimeFilter());
        }
        return horarioApertura;
    }

    public void setHorarioApertura(LocalTimeFilter horarioApertura) {
        this.horarioApertura = horarioApertura;
    }

    public LocalTimeFilter getHorarioCierre() {
        return horarioCierre;
    }

    public Optional<LocalTimeFilter> optionalHorarioCierre() {
        return Optional.ofNullable(horarioCierre);
    }

    public LocalTimeFilter horarioCierre() {
        if (horarioCierre == null) {
            setHorarioCierre(new LocalTimeFilter());
        }
        return horarioCierre;
    }

    public void setHorarioCierre(LocalTimeFilter horarioCierre) {
        this.horarioCierre = horarioCierre;
    }

    public StringFilter getDescripcion() {
        return descripcion;
    }

    public Optional<StringFilter> optionalDescripcion() {
        return Optional.ofNullable(descripcion);
    }

    public StringFilter descripcion() {
        if (descripcion == null) {
            setDescripcion(new StringFilter());
        }
        return descripcion;
    }

    public void setDescripcion(StringFilter descripcion) {
        this.descripcion = descripcion;
    }

    public StringFilter getUrlCertificadoCtl() {
        return urlCertificadoCtl;
    }

    public Optional<StringFilter> optionalUrlCertificadoCtl() {
        return Optional.ofNullable(urlCertificadoCtl);
    }

    public StringFilter urlCertificadoCtl() {
        if (urlCertificadoCtl == null) {
            setUrlCertificadoCtl(new StringFilter());
        }
        return urlCertificadoCtl;
    }

    public void setUrlCertificadoCtl(StringFilter urlCertificadoCtl) {
        this.urlCertificadoCtl = urlCertificadoCtl;
    }

    public LongFilter getFotoSitioId() {
        return fotoSitioId;
    }

    public Optional<LongFilter> optionalFotoSitioId() {
        return Optional.ofNullable(fotoSitioId);
    }

    public LongFilter fotoSitioId() {
        if (fotoSitioId == null) {
            setFotoSitioId(new LongFilter());
        }
        return fotoSitioId;
    }

    public void setFotoSitioId(LongFilter fotoSitioId) {
        this.fotoSitioId = fotoSitioId;
    }

    public LongFilter getEspacioId() {
        return espacioId;
    }

    public Optional<LongFilter> optionalEspacioId() {
        return Optional.ofNullable(espacioId);
    }

    public LongFilter espacioId() {
        if (espacioId == null) {
            setEspacioId(new LongFilter());
        }
        return espacioId;
    }

    public void setEspacioId(LongFilter espacioId) {
        this.espacioId = espacioId;
    }

    public LongFilter getTarifaId() {
        return tarifaId;
    }

    public Optional<LongFilter> optionalTarifaId() {
        return Optional.ofNullable(tarifaId);
    }

    public LongFilter tarifaId() {
        if (tarifaId == null) {
            setTarifaId(new LongFilter());
        }
        return tarifaId;
    }

    public void setTarifaId(LongFilter tarifaId) {
        this.tarifaId = tarifaId;
    }

    public LongFilter getFavoritoId() {
        return favoritoId;
    }

    public Optional<LongFilter> optionalFavoritoId() {
        return Optional.ofNullable(favoritoId);
    }

    public LongFilter favoritoId() {
        if (favoritoId == null) {
            setFavoritoId(new LongFilter());
        }
        return favoritoId;
    }

    public void setFavoritoId(LongFilter favoritoId) {
        this.favoritoId = favoritoId;
    }

    public LongFilter getResenaId() {
        return resenaId;
    }

    public Optional<LongFilter> optionalResenaId() {
        return Optional.ofNullable(resenaId);
    }

    public LongFilter resenaId() {
        if (resenaId == null) {
            setResenaId(new LongFilter());
        }
        return resenaId;
    }

    public void setResenaId(LongFilter resenaId) {
        this.resenaId = resenaId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final SitioCriteria that = (SitioCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(nombre, that.nombre) &&
            Objects.equals(direccion, that.direccion) &&
            Objects.equals(telefono, that.telefono) &&
            Objects.equals(horarioApertura, that.horarioApertura) &&
            Objects.equals(horarioCierre, that.horarioCierre) &&
            Objects.equals(descripcion, that.descripcion) &&
            Objects.equals(urlCertificadoCtl, that.urlCertificadoCtl) &&
            Objects.equals(fotoSitioId, that.fotoSitioId) &&
            Objects.equals(espacioId, that.espacioId) &&
            Objects.equals(tarifaId, that.tarifaId) &&
            Objects.equals(favoritoId, that.favoritoId) &&
            Objects.equals(resenaId, that.resenaId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            nombre,
            direccion,
            telefono,
            horarioApertura,
            horarioCierre,
            descripcion,
            urlCertificadoCtl,
            fotoSitioId,
            espacioId,
            tarifaId,
            favoritoId,
            resenaId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SitioCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNombre().map(f -> "nombre=" + f + ", ").orElse("") +
            optionalDireccion().map(f -> "direccion=" + f + ", ").orElse("") +
            optionalTelefono().map(f -> "telefono=" + f + ", ").orElse("") +
            optionalHorarioApertura().map(f -> "horarioApertura=" + f + ", ").orElse("") +
            optionalHorarioCierre().map(f -> "horarioCierre=" + f + ", ").orElse("") +
            optionalDescripcion().map(f -> "descripcion=" + f + ", ").orElse("") +
            optionalUrlCertificadoCtl().map(f -> "urlCertificadoCtl=" + f + ", ").orElse("") +
            optionalFotoSitioId().map(f -> "fotoSitioId=" + f + ", ").orElse("") +
            optionalEspacioId().map(f -> "espacioId=" + f + ", ").orElse("") +
            optionalTarifaId().map(f -> "tarifaId=" + f + ", ").orElse("") +
            optionalFavoritoId().map(f -> "favoritoId=" + f + ", ").orElse("") +
            optionalResenaId().map(f -> "resenaId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
