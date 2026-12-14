import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getReservas } from 'app/entities/reserva/reserva.reducer';
import { EstadoPago } from 'app/shared/model/enumerations/estado-pago.model';
import { MetodoPago } from 'app/shared/model/enumerations/metodo-pago.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './pago.reducer';

export const PagoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const reservas = useAppSelector(state => state.reserva.entities);
  const pagoEntity = useAppSelector(state => state.pago.entity);
  const loading = useAppSelector(state => state.pago.loading);
  const updating = useAppSelector(state => state.pago.updating);
  const updateSuccess = useAppSelector(state => state.pago.updateSuccess);
  const metodoPagoValues = Object.keys(MetodoPago);
  const estadoPagoValues = Object.keys(EstadoPago);

  const handleClose = () => {
    navigate(`/pago${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getReservas({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }
    if (values.monto !== undefined && typeof values.monto !== 'number') {
      values.monto = Number(values.monto);
    }
    values.fechaDeCreacion = convertDateTimeToServer(values.fechaDeCreacion);
    values.procesadoEn = convertDateTimeToServer(values.procesadoEn);

    const entity = {
      ...pagoEntity,
      ...values,
      reserva: reservas.find(it => it.id.toString() === values.reserva?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {
          fechaDeCreacion: displayDefaultDateTime(),
          procesadoEn: displayDefaultDateTime(),
        }
      : {
          metodoPago: 'NEQUI',
          estadoPago: 'PENDIENTE',
          ...pagoEntity,
          fechaDeCreacion: convertDateTimeFromServer(pagoEntity.fechaDeCreacion),
          procesadoEn: convertDateTimeFromServer(pagoEntity.procesadoEn),
          reserva: pagoEntity?.reserva?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.pago.home.createOrEditLabel" data-cy="PagoCreateUpdateHeading">
            Crear o editar Pago
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="pago-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Monto"
                id="pago-monto"
                name="monto"
                data-cy="monto"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField label="Metodo Pago" id="pago-metodoPago" name="metodoPago" data-cy="metodoPago" type="select">
                {metodoPagoValues.map(metodoPago => (
                  <option value={metodoPago} key={metodoPago}>
                    {metodoPago}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField label="Estado Pago" id="pago-estadoPago" name="estadoPago" data-cy="estadoPago" type="select">
                {estadoPagoValues.map(estadoPago => (
                  <option value={estadoPago} key={estadoPago}>
                    {estadoPago}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Referencia Externa"
                id="pago-referenciaExterna"
                name="referenciaExterna"
                data-cy="referenciaExterna"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha De Creacion"
                id="pago-fechaDeCreacion"
                name="fechaDeCreacion"
                data-cy="fechaDeCreacion"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Procesado En"
                id="pago-procesadoEn"
                name="procesadoEn"
                data-cy="procesadoEn"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Comprobante Url"
                id="pago-comprobanteUrl"
                name="comprobanteUrl"
                data-cy="comprobanteUrl"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField id="pago-reserva" name="reserva" data-cy="reserva" label="Reserva" type="select" required>
                <option value="" key="0" />
                {reservas
                  ? reservas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.codigoReserva}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/pago" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default PagoUpdate;
