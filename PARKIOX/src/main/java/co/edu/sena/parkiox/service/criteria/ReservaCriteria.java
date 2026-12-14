package co.edu.sena.parkiox.service.criteria;

import co.edu.sena.parkiox.domain.enumeration.EstadoReserva;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link co.edu.sena.parkiox.domain.Reserva} entity. This class is used
 * in {@link co.edu.sena.parkiox.web.rest.ReservaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /reservas?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReservaCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EstadoReserva
     */
    public static class EstadoReservaFilter extends Filter<EstadoReserva> {

        public EstadoReservaFilter() {}

        public EstadoReservaFilter(EstadoReservaFilter filter) {
            super(filter);
        }

        @Override
        public EstadoReservaFilter copy() {
            return new EstadoReservaFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigoReserva;

    private InstantFilter fechaReserva;

    private InstantFilter fechaInicio;

    private InstantFilter fechaFin;

    private BigDecimalFilter valorTotal;

    private EstadoReservaFilter estado;

    private StringFilter observaciones;

    private InstantFilter fechaCancelacion;

    private LongFilter historialId;

    private LongFilter resenaId;

    private LongFilter pagoId;

    private LongFilter cuentaId;

    private LongFilter vehiculoId;

    private LongFilter espacioId;

    private Boolean distinct;

    public ReservaCriteria() {}

    public ReservaCriteria(ReservaCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codigoReserva = other.optionalCodigoReserva().map(StringFilter::copy).orElse(null);
        this.fechaReserva = other.optionalFechaReserva().map(InstantFilter::copy).orElse(null);
        this.fechaInicio = other.optionalFechaInicio().map(InstantFilter::copy).orElse(null);
        this.fechaFin = other.optionalFechaFin().map(InstantFilter::copy).orElse(null);
        this.valorTotal = other.optionalValorTotal().map(BigDecimalFilter::copy).orElse(null);
        this.estado = other.optionalEstado().map(EstadoReservaFilter::copy).orElse(null);
        this.observaciones = other.optionalObservaciones().map(StringFilter::copy).orElse(null);
        this.fechaCancelacion = other.optionalFechaCancelacion().map(InstantFilter::copy).orElse(null);
        this.historialId = other.optionalHistorialId().map(LongFilter::copy).orElse(null);
        this.resenaId = other.optionalResenaId().map(LongFilter::copy).orElse(null);
        this.pagoId = other.optionalPagoId().map(LongFilter::copy).orElse(null);
        this.cuentaId = other.optionalCuentaId().map(LongFilter::copy).orElse(null);
        this.vehiculoId = other.optionalVehiculoId().map(LongFilter::copy).orElse(null);
        this.espacioId = other.optionalEspacioId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ReservaCriteria copy() {
        return new ReservaCriteria(this);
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

    public StringFilter getCodigoReserva() {
        return codigoReserva;
    }

    public Optional<StringFilter> optionalCodigoReserva() {
        return Optional.ofNullable(codigoReserva);
    }

    public StringFilter codigoReserva() {
        if (codigoReserva == null) {
            setCodigoReserva(new StringFilter());
        }
        return codigoReserva;
    }

    public void setCodigoReserva(StringFilter codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public InstantFilter getFechaReserva() {
        return fechaReserva;
    }

    public Optional<InstantFilter> optionalFechaReserva() {
        return Optional.ofNullable(fechaReserva);
    }

    public InstantFilter fechaReserva() {
        if (fechaReserva == null) {
            setFechaReserva(new InstantFilter());
        }
        return fechaReserva;
    }

    public void setFechaReserva(InstantFilter fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public InstantFilter getFechaInicio() {
        return fechaInicio;
    }

    public Optional<InstantFilter> optionalFechaInicio() {
        return Optional.ofNullable(fechaInicio);
    }

    public InstantFilter fechaInicio() {
        if (fechaInicio == null) {
            setFechaInicio(new InstantFilter());
        }
        return fechaInicio;
    }

    public void setFechaInicio(InstantFilter fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public InstantFilter getFechaFin() {
        return fechaFin;
    }

    public Optional<InstantFilter> optionalFechaFin() {
        return Optional.ofNullable(fechaFin);
    }

    public InstantFilter fechaFin() {
        if (fechaFin == null) {
            setFechaFin(new InstantFilter());
        }
        return fechaFin;
    }

    public void setFechaFin(InstantFilter fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BigDecimalFilter getValorTotal() {
        return valorTotal;
    }

    public Optional<BigDecimalFilter> optionalValorTotal() {
        return Optional.ofNullable(valorTotal);
    }

    public BigDecimalFilter valorTotal() {
        if (valorTotal == null) {
            setValorTotal(new BigDecimalFilter());
        }
        return valorTotal;
    }

    public void setValorTotal(BigDecimalFilter valorTotal) {
        this.valorTotal = valorTotal;
    }

    public EstadoReservaFilter getEstado() {
        return estado;
    }

    public Optional<EstadoReservaFilter> optionalEstado() {
        return Optional.ofNullable(estado);
    }

    public EstadoReservaFilter estado() {
        if (estado == null) {
            setEstado(new EstadoReservaFilter());
        }
        return estado;
    }

    public void setEstado(EstadoReservaFilter estado) {
        this.estado = estado;
    }

    public StringFilter getObservaciones() {
        return observaciones;
    }

    public Optional<StringFilter> optionalObservaciones() {
        return Optional.ofNullable(observaciones);
    }

    public StringFilter observaciones() {
        if (observaciones == null) {
            setObservaciones(new StringFilter());
        }
        return observaciones;
    }

    public void setObservaciones(StringFilter observaciones) {
        this.observaciones = observaciones;
    }

    public InstantFilter getFechaCancelacion() {
        return fechaCancelacion;
    }

    public Optional<InstantFilter> optionalFechaCancelacion() {
        return Optional.ofNullable(fechaCancelacion);
    }

    public InstantFilter fechaCancelacion() {
        if (fechaCancelacion == null) {
            setFechaCancelacion(new InstantFilter());
        }
        return fechaCancelacion;
    }

    public void setFechaCancelacion(InstantFilter fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public LongFilter getHistorialId() {
        return historialId;
    }

    public Optional<LongFilter> optionalHistorialId() {
        return Optional.ofNullable(historialId);
    }

    public LongFilter historialId() {
        if (historialId == null) {
            setHistorialId(new LongFilter());
        }
        return historialId;
    }

    public void setHistorialId(LongFilter historialId) {
        this.historialId = historialId;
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

    public LongFilter getPagoId() {
        return pagoId;
    }

    public Optional<LongFilter> optionalPagoId() {
        return Optional.ofNullable(pagoId);
    }

    public LongFilter pagoId() {
        if (pagoId == null) {
            setPagoId(new LongFilter());
        }
        return pagoId;
    }

    public void setPagoId(LongFilter pagoId) {
        this.pagoId = pagoId;
    }

    public LongFilter getCuentaId() {
        return cuentaId;
    }

    public Optional<LongFilter> optionalCuentaId() {
        return Optional.ofNullable(cuentaId);
    }

    public LongFilter cuentaId() {
        if (cuentaId == null) {
            setCuentaId(new LongFilter());
        }
        return cuentaId;
    }

    public void setCuentaId(LongFilter cuentaId) {
        this.cuentaId = cuentaId;
    }

    public LongFilter getVehiculoId() {
        return vehiculoId;
    }

    public Optional<LongFilter> optionalVehiculoId() {
        return Optional.ofNullable(vehiculoId);
    }

    public LongFilter vehiculoId() {
        if (vehiculoId == null) {
            setVehiculoId(new LongFilter());
        }
        return vehiculoId;
    }

    public void setVehiculoId(LongFilter vehiculoId) {
        this.vehiculoId = vehiculoId;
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
        final ReservaCriteria that = (ReservaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigoReserva, that.codigoReserva) &&
            Objects.equals(fechaReserva, that.fechaReserva) &&
            Objects.equals(fechaInicio, that.fechaInicio) &&
            Objects.equals(fechaFin, that.fechaFin) &&
            Objects.equals(valorTotal, that.valorTotal) &&
            Objects.equals(estado, that.estado) &&
            Objects.equals(observaciones, that.observaciones) &&
            Objects.equals(fechaCancelacion, that.fechaCancelacion) &&
            Objects.equals(historialId, that.historialId) &&
            Objects.equals(resenaId, that.resenaId) &&
            Objects.equals(pagoId, that.pagoId) &&
            Objects.equals(cuentaId, that.cuentaId) &&
            Objects.equals(vehiculoId, that.vehiculoId) &&
            Objects.equals(espacioId, that.espacioId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigoReserva,
            fechaReserva,
            fechaInicio,
            fechaFin,
            valorTotal,
            estado,
            observaciones,
            fechaCancelacion,
            historialId,
            resenaId,
            pagoId,
            cuentaId,
            vehiculoId,
            espacioId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReservaCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodigoReserva().map(f -> "codigoReserva=" + f + ", ").orElse("") +
            optionalFechaReserva().map(f -> "fechaReserva=" + f + ", ").orElse("") +
            optionalFechaInicio().map(f -> "fechaInicio=" + f + ", ").orElse("") +
            optionalFechaFin().map(f -> "fechaFin=" + f + ", ").orElse("") +
            optionalValorTotal().map(f -> "valorTotal=" + f + ", ").orElse("") +
            optionalEstado().map(f -> "estado=" + f + ", ").orElse("") +
            optionalObservaciones().map(f -> "observaciones=" + f + ", ").orElse("") +
            optionalFechaCancelacion().map(f -> "fechaCancelacion=" + f + ", ").orElse("") +
            optionalHistorialId().map(f -> "historialId=" + f + ", ").orElse("") +
            optionalResenaId().map(f -> "resenaId=" + f + ", ").orElse("") +
            optionalPagoId().map(f -> "pagoId=" + f + ", ").orElse("") +
            optionalCuentaId().map(f -> "cuentaId=" + f + ", ").orElse("") +
            optionalVehiculoId().map(f -> "vehiculoId=" + f + ", ").orElse("") +
            optionalEspacioId().map(f -> "espacioId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
