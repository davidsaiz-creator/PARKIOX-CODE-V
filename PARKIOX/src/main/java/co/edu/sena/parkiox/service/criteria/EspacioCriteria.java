package co.edu.sena.parkiox.service.criteria;

import co.edu.sena.parkiox.domain.enumeration.TipoVehiculo;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link co.edu.sena.parkiox.domain.Espacio} entity. This class is used
 * in {@link co.edu.sena.parkiox.web.rest.EspacioResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /espacios?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EspacioCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TipoVehiculo
     */
    public static class TipoVehiculoFilter extends Filter<TipoVehiculo> {

        public TipoVehiculoFilter() {}

        public TipoVehiculoFilter(TipoVehiculoFilter filter) {
            super(filter);
        }

        @Override
        public TipoVehiculoFilter copy() {
            return new TipoVehiculoFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter numero;

    private BigDecimalFilter largo;

    private BigDecimalFilter ancho;

    private BigDecimalFilter alturaMaxima;

    private TipoVehiculoFilter tipoVehiculo;

    private LongFilter fotoEspacioId;

    private LongFilter reservaId;

    private LongFilter registroEntradaSalidaId;

    private LongFilter sitioId;

    private Boolean distinct;

    public EspacioCriteria() {}

    public EspacioCriteria(EspacioCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.numero = other.optionalNumero().map(StringFilter::copy).orElse(null);
        this.largo = other.optionalLargo().map(BigDecimalFilter::copy).orElse(null);
        this.ancho = other.optionalAncho().map(BigDecimalFilter::copy).orElse(null);
        this.alturaMaxima = other.optionalAlturaMaxima().map(BigDecimalFilter::copy).orElse(null);
        this.tipoVehiculo = other.optionalTipoVehiculo().map(TipoVehiculoFilter::copy).orElse(null);
        this.fotoEspacioId = other.optionalFotoEspacioId().map(LongFilter::copy).orElse(null);
        this.reservaId = other.optionalReservaId().map(LongFilter::copy).orElse(null);
        this.registroEntradaSalidaId = other.optionalRegistroEntradaSalidaId().map(LongFilter::copy).orElse(null);
        this.sitioId = other.optionalSitioId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public EspacioCriteria copy() {
        return new EspacioCriteria(this);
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

    public StringFilter getNumero() {
        return numero;
    }

    public Optional<StringFilter> optionalNumero() {
        return Optional.ofNullable(numero);
    }

    public StringFilter numero() {
        if (numero == null) {
            setNumero(new StringFilter());
        }
        return numero;
    }

    public void setNumero(StringFilter numero) {
        this.numero = numero;
    }

    public BigDecimalFilter getLargo() {
        return largo;
    }

    public Optional<BigDecimalFilter> optionalLargo() {
        return Optional.ofNullable(largo);
    }

    public BigDecimalFilter largo() {
        if (largo == null) {
            setLargo(new BigDecimalFilter());
        }
        return largo;
    }

    public void setLargo(BigDecimalFilter largo) {
        this.largo = largo;
    }

    public BigDecimalFilter getAncho() {
        return ancho;
    }

    public Optional<BigDecimalFilter> optionalAncho() {
        return Optional.ofNullable(ancho);
    }

    public BigDecimalFilter ancho() {
        if (ancho == null) {
            setAncho(new BigDecimalFilter());
        }
        return ancho;
    }

    public void setAncho(BigDecimalFilter ancho) {
        this.ancho = ancho;
    }

    public BigDecimalFilter getAlturaMaxima() {
        return alturaMaxima;
    }

    public Optional<BigDecimalFilter> optionalAlturaMaxima() {
        return Optional.ofNullable(alturaMaxima);
    }

    public BigDecimalFilter alturaMaxima() {
        if (alturaMaxima == null) {
            setAlturaMaxima(new BigDecimalFilter());
        }
        return alturaMaxima;
    }

    public void setAlturaMaxima(BigDecimalFilter alturaMaxima) {
        this.alturaMaxima = alturaMaxima;
    }

    public TipoVehiculoFilter getTipoVehiculo() {
        return tipoVehiculo;
    }

    public Optional<TipoVehiculoFilter> optionalTipoVehiculo() {
        return Optional.ofNullable(tipoVehiculo);
    }

    public TipoVehiculoFilter tipoVehiculo() {
        if (tipoVehiculo == null) {
            setTipoVehiculo(new TipoVehiculoFilter());
        }
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculoFilter tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public LongFilter getFotoEspacioId() {
        return fotoEspacioId;
    }

    public Optional<LongFilter> optionalFotoEspacioId() {
        return Optional.ofNullable(fotoEspacioId);
    }

    public LongFilter fotoEspacioId() {
        if (fotoEspacioId == null) {
            setFotoEspacioId(new LongFilter());
        }
        return fotoEspacioId;
    }

    public void setFotoEspacioId(LongFilter fotoEspacioId) {
        this.fotoEspacioId = fotoEspacioId;
    }

    public LongFilter getReservaId() {
        return reservaId;
    }

    public Optional<LongFilter> optionalReservaId() {
        return Optional.ofNullable(reservaId);
    }

    public LongFilter reservaId() {
        if (reservaId == null) {
            setReservaId(new LongFilter());
        }
        return reservaId;
    }

    public void setReservaId(LongFilter reservaId) {
        this.reservaId = reservaId;
    }

    public LongFilter getRegistroEntradaSalidaId() {
        return registroEntradaSalidaId;
    }

    public Optional<LongFilter> optionalRegistroEntradaSalidaId() {
        return Optional.ofNullable(registroEntradaSalidaId);
    }

    public LongFilter registroEntradaSalidaId() {
        if (registroEntradaSalidaId == null) {
            setRegistroEntradaSalidaId(new LongFilter());
        }
        return registroEntradaSalidaId;
    }

    public void setRegistroEntradaSalidaId(LongFilter registroEntradaSalidaId) {
        this.registroEntradaSalidaId = registroEntradaSalidaId;
    }

    public LongFilter getSitioId() {
        return sitioId;
    }

    public Optional<LongFilter> optionalSitioId() {
        return Optional.ofNullable(sitioId);
    }

    public LongFilter sitioId() {
        if (sitioId == null) {
            setSitioId(new LongFilter());
        }
        return sitioId;
    }

    public void setSitioId(LongFilter sitioId) {
        this.sitioId = sitioId;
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
        final EspacioCriteria that = (EspacioCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(numero, that.numero) &&
            Objects.equals(largo, that.largo) &&
            Objects.equals(ancho, that.ancho) &&
            Objects.equals(alturaMaxima, that.alturaMaxima) &&
            Objects.equals(tipoVehiculo, that.tipoVehiculo) &&
            Objects.equals(fotoEspacioId, that.fotoEspacioId) &&
            Objects.equals(reservaId, that.reservaId) &&
            Objects.equals(registroEntradaSalidaId, that.registroEntradaSalidaId) &&
            Objects.equals(sitioId, that.sitioId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            numero,
            largo,
            ancho,
            alturaMaxima,
            tipoVehiculo,
            fotoEspacioId,
            reservaId,
            registroEntradaSalidaId,
            sitioId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EspacioCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNumero().map(f -> "numero=" + f + ", ").orElse("") +
            optionalLargo().map(f -> "largo=" + f + ", ").orElse("") +
            optionalAncho().map(f -> "ancho=" + f + ", ").orElse("") +
            optionalAlturaMaxima().map(f -> "alturaMaxima=" + f + ", ").orElse("") +
            optionalTipoVehiculo().map(f -> "tipoVehiculo=" + f + ", ").orElse("") +
            optionalFotoEspacioId().map(f -> "fotoEspacioId=" + f + ", ").orElse("") +
            optionalReservaId().map(f -> "reservaId=" + f + ", ").orElse("") +
            optionalRegistroEntradaSalidaId().map(f -> "registroEntradaSalidaId=" + f + ", ").orElse("") +
            optionalSitioId().map(f -> "sitioId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
