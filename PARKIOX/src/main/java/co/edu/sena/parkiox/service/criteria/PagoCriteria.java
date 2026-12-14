package co.edu.sena.parkiox.service.criteria;

import co.edu.sena.parkiox.domain.enumeration.EstadoPago;
import co.edu.sena.parkiox.domain.enumeration.MetodoPago;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link co.edu.sena.parkiox.domain.Pago} entity. This class is used
 * in {@link co.edu.sena.parkiox.web.rest.PagoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /pagos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PagoCriteria implements Serializable, Criteria {

    /**
     * Class for filtering MetodoPago
     */
    public static class MetodoPagoFilter extends Filter<MetodoPago> {

        public MetodoPagoFilter() {}

        public MetodoPagoFilter(MetodoPagoFilter filter) {
            super(filter);
        }

        @Override
        public MetodoPagoFilter copy() {
            return new MetodoPagoFilter(this);
        }
    }

    /**
     * Class for filtering EstadoPago
     */
    public static class EstadoPagoFilter extends Filter<EstadoPago> {

        public EstadoPagoFilter() {}

        public EstadoPagoFilter(EstadoPagoFilter filter) {
            super(filter);
        }

        @Override
        public EstadoPagoFilter copy() {
            return new EstadoPagoFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter monto;

    private MetodoPagoFilter metodoPago;

    private EstadoPagoFilter estadoPago;

    private StringFilter referenciaExterna;

    private InstantFilter fechaDeCreacion;

    private InstantFilter procesadoEn;

    private StringFilter comprobanteUrl;

    private LongFilter reservaId;

    private Boolean distinct;

    public PagoCriteria() {}

    public PagoCriteria(PagoCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.monto = other.optionalMonto().map(BigDecimalFilter::copy).orElse(null);
        this.metodoPago = other.optionalMetodoPago().map(MetodoPagoFilter::copy).orElse(null);
        this.estadoPago = other.optionalEstadoPago().map(EstadoPagoFilter::copy).orElse(null);
        this.referenciaExterna = other.optionalReferenciaExterna().map(StringFilter::copy).orElse(null);
        this.fechaDeCreacion = other.optionalFechaDeCreacion().map(InstantFilter::copy).orElse(null);
        this.procesadoEn = other.optionalProcesadoEn().map(InstantFilter::copy).orElse(null);
        this.comprobanteUrl = other.optionalComprobanteUrl().map(StringFilter::copy).orElse(null);
        this.reservaId = other.optionalReservaId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PagoCriteria copy() {
        return new PagoCriteria(this);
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

    public BigDecimalFilter getMonto() {
        return monto;
    }

    public Optional<BigDecimalFilter> optionalMonto() {
        return Optional.ofNullable(monto);
    }

    public BigDecimalFilter monto() {
        if (monto == null) {
            setMonto(new BigDecimalFilter());
        }
        return monto;
    }

    public void setMonto(BigDecimalFilter monto) {
        this.monto = monto;
    }

    public MetodoPagoFilter getMetodoPago() {
        return metodoPago;
    }

    public Optional<MetodoPagoFilter> optionalMetodoPago() {
        return Optional.ofNullable(metodoPago);
    }

    public MetodoPagoFilter metodoPago() {
        if (metodoPago == null) {
            setMetodoPago(new MetodoPagoFilter());
        }
        return metodoPago;
    }

    public void setMetodoPago(MetodoPagoFilter metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoPagoFilter getEstadoPago() {
        return estadoPago;
    }

    public Optional<EstadoPagoFilter> optionalEstadoPago() {
        return Optional.ofNullable(estadoPago);
    }

    public EstadoPagoFilter estadoPago() {
        if (estadoPago == null) {
            setEstadoPago(new EstadoPagoFilter());
        }
        return estadoPago;
    }

    public void setEstadoPago(EstadoPagoFilter estadoPago) {
        this.estadoPago = estadoPago;
    }

    public StringFilter getReferenciaExterna() {
        return referenciaExterna;
    }

    public Optional<StringFilter> optionalReferenciaExterna() {
        return Optional.ofNullable(referenciaExterna);
    }

    public StringFilter referenciaExterna() {
        if (referenciaExterna == null) {
            setReferenciaExterna(new StringFilter());
        }
        return referenciaExterna;
    }

    public void setReferenciaExterna(StringFilter referenciaExterna) {
        this.referenciaExterna = referenciaExterna;
    }

    public InstantFilter getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    public Optional<InstantFilter> optionalFechaDeCreacion() {
        return Optional.ofNullable(fechaDeCreacion);
    }

    public InstantFilter fechaDeCreacion() {
        if (fechaDeCreacion == null) {
            setFechaDeCreacion(new InstantFilter());
        }
        return fechaDeCreacion;
    }

    public void setFechaDeCreacion(InstantFilter fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    public InstantFilter getProcesadoEn() {
        return procesadoEn;
    }

    public Optional<InstantFilter> optionalProcesadoEn() {
        return Optional.ofNullable(procesadoEn);
    }

    public InstantFilter procesadoEn() {
        if (procesadoEn == null) {
            setProcesadoEn(new InstantFilter());
        }
        return procesadoEn;
    }

    public void setProcesadoEn(InstantFilter procesadoEn) {
        this.procesadoEn = procesadoEn;
    }

    public StringFilter getComprobanteUrl() {
        return comprobanteUrl;
    }

    public Optional<StringFilter> optionalComprobanteUrl() {
        return Optional.ofNullable(comprobanteUrl);
    }

    public StringFilter comprobanteUrl() {
        if (comprobanteUrl == null) {
            setComprobanteUrl(new StringFilter());
        }
        return comprobanteUrl;
    }

    public void setComprobanteUrl(StringFilter comprobanteUrl) {
        this.comprobanteUrl = comprobanteUrl;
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
        final PagoCriteria that = (PagoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(monto, that.monto) &&
            Objects.equals(metodoPago, that.metodoPago) &&
            Objects.equals(estadoPago, that.estadoPago) &&
            Objects.equals(referenciaExterna, that.referenciaExterna) &&
            Objects.equals(fechaDeCreacion, that.fechaDeCreacion) &&
            Objects.equals(procesadoEn, that.procesadoEn) &&
            Objects.equals(comprobanteUrl, that.comprobanteUrl) &&
            Objects.equals(reservaId, that.reservaId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            monto,
            metodoPago,
            estadoPago,
            referenciaExterna,
            fechaDeCreacion,
            procesadoEn,
            comprobanteUrl,
            reservaId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PagoCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMonto().map(f -> "monto=" + f + ", ").orElse("") +
            optionalMetodoPago().map(f -> "metodoPago=" + f + ", ").orElse("") +
            optionalEstadoPago().map(f -> "estadoPago=" + f + ", ").orElse("") +
            optionalReferenciaExterna().map(f -> "referenciaExterna=" + f + ", ").orElse("") +
            optionalFechaDeCreacion().map(f -> "fechaDeCreacion=" + f + ", ").orElse("") +
            optionalProcesadoEn().map(f -> "procesadoEn=" + f + ", ").orElse("") +
            optionalComprobanteUrl().map(f -> "comprobanteUrl=" + f + ", ").orElse("") +
            optionalReservaId().map(f -> "reservaId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
