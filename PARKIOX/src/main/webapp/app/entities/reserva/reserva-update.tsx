import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCuentas } from 'app/entities/cuenta/cuenta.reducer';
import { getEntities as getEspacios } from 'app/entities/espacio/espacio.reducer';
import { getEntities as getVehiculos } from 'app/entities/vehiculo/vehiculo.reducer';
import { EstadoReserva } from 'app/shared/model/enumerations/estado-reserva.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './reserva.reducer';

export const ReservaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const cuentas = useAppSelector(state => state.cuenta.entities);
  const vehiculos = useAppSelector(state => state.vehiculo.entities);
  const espacios = useAppSelector(state => state.espacio.entities);
  const reservaEntity = useAppSelector(state => state.reserva.entity);
  const loading = useAppSelector(state => state.reserva.loading);
  const updating = useAppSelector(state => state.reserva.updating);
  const updateSuccess = useAppSelector(state => state.reserva.updateSuccess);
  const estadoReservaValues = Object.keys(EstadoReserva);

  const handleClose = () => {
    navigate(`/reserva${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getCuentas({}));
    dispatch(getVehiculos({}));
    dispatch(getEspacios({}));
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
    values.fechaReserva = convertDateTimeToServer(values.fechaReserva);
    values.fechaInicio = convertDateTimeToServer(values.fechaInicio);
    values.fechaFin = convertDateTimeToServer(values.fechaFin);
    if (values.valorTotal !== undefined && typeof values.valorTotal !== 'number') {
      values.valorTotal = Number(values.valorTotal);
    }
    values.fechaCancelacion = convertDateTimeToServer(values.fechaCancelacion);

    const entity = {
      ...reservaEntity,
      ...values,
      cuenta: cuentas.find(it => it.id.toString() === values.cuenta?.toString()),
      vehiculo: vehiculos.find(it => it.id.toString() === values.vehiculo?.toString()),
      espacio: espacios.find(it => it.id.toString() === values.espacio?.toString()),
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
          fechaReserva: displayDefaultDateTime(),
          fechaInicio: displayDefaultDateTime(),
          fechaFin: displayDefaultDateTime(),
          fechaCancelacion: displayDefaultDateTime(),
        }
      : {
          estado: 'PENDIENTE',
          ...reservaEntity,
          fechaReserva: convertDateTimeFromServer(reservaEntity.fechaReserva),
          fechaInicio: convertDateTimeFromServer(reservaEntity.fechaInicio),
          fechaFin: convertDateTimeFromServer(reservaEntity.fechaFin),
          fechaCancelacion: convertDateTimeFromServer(reservaEntity.fechaCancelacion),
          cuenta: reservaEntity?.cuenta?.id,
          vehiculo: reservaEntity?.vehiculo?.id,
          espacio: reservaEntity?.espacio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.reserva.home.createOrEditLabel" data-cy="ReservaCreateUpdateHeading">
            Crear o editar Reserva
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="reserva-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Codigo Reserva"
                id="reserva-codigoReserva"
                name="codigoReserva"
                data-cy="codigoReserva"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha Reserva"
                id="reserva-fechaReserva"
                name="fechaReserva"
                data-cy="fechaReserva"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Fecha Inicio"
                id="reserva-fechaInicio"
                name="fechaInicio"
                data-cy="fechaInicio"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Fecha Fin"
                id="reserva-fechaFin"
                name="fechaFin"
                data-cy="fechaFin"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Valor Total"
                id="reserva-valorTotal"
                name="valorTotal"
                data-cy="valorTotal"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField label="Estado" id="reserva-estado" name="estado" data-cy="estado" type="select">
                {estadoReservaValues.map(estadoReserva => (
                  <option value={estadoReserva} key={estadoReserva}>
                    {estadoReserva}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Observaciones"
                id="reserva-observaciones"
                name="observaciones"
                data-cy="observaciones"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha Cancelacion"
                id="reserva-fechaCancelacion"
                name="fechaCancelacion"
                data-cy="fechaCancelacion"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
              />
              <ValidatedField id="reserva-cuenta" name="cuenta" data-cy="cuenta" label="Cuenta" type="select" required>
                <option value="" key="0" />
                {cuentas
                  ? cuentas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.numeroDocumento}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="reserva-vehiculo" name="vehiculo" data-cy="vehiculo" label="Vehiculo" type="select" required>
                <option value="" key="0" />
                {vehiculos
                  ? vehiculos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.placa}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="reserva-espacio" name="espacio" data-cy="espacio" label="Espacio" type="select" required>
                <option value="" key="0" />
                {espacios
                  ? espacios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.numero}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/reserva" replace variant="info">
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

export default ReservaUpdate;
