import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getEspacios } from 'app/entities/espacio/espacio.reducer';
import { getEntities as getTarifas } from 'app/entities/tarifa/tarifa.reducer';
import { getEntities as getVehiculos } from 'app/entities/vehiculo/vehiculo.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './registro-entrada-salida.reducer';

export const RegistroEntradaSalidaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const espacios = useAppSelector(state => state.espacio.entities);
  const tarifas = useAppSelector(state => state.tarifa.entities);
  const vehiculos = useAppSelector(state => state.vehiculo.entities);
  const registroEntradaSalidaEntity = useAppSelector(state => state.registroEntradaSalida.entity);
  const loading = useAppSelector(state => state.registroEntradaSalida.loading);
  const updating = useAppSelector(state => state.registroEntradaSalida.updating);
  const updateSuccess = useAppSelector(state => state.registroEntradaSalida.updateSuccess);

  const handleClose = () => {
    navigate(`/registro-entrada-salida${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getEspacios({}));
    dispatch(getTarifas({}));
    dispatch(getVehiculos({}));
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
    values.fechaHoraEntrada = convertDateTimeToServer(values.fechaHoraEntrada);
    values.fechaHoraSalida = convertDateTimeToServer(values.fechaHoraSalida);
    if (values.montoCobrado !== undefined && typeof values.montoCobrado !== 'number') {
      values.montoCobrado = Number(values.montoCobrado);
    }

    const entity = {
      ...registroEntradaSalidaEntity,
      ...values,
      espacio: espacios.find(it => it.id.toString() === values.espacio?.toString()),
      tarifa: tarifas.find(it => it.id.toString() === values.tarifa?.toString()),
      vehiculo: vehiculos.find(it => it.id.toString() === values.vehiculo?.toString()),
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
          fechaHoraEntrada: displayDefaultDateTime(),
          fechaHoraSalida: displayDefaultDateTime(),
        }
      : {
          ...registroEntradaSalidaEntity,
          fechaHoraEntrada: convertDateTimeFromServer(registroEntradaSalidaEntity.fechaHoraEntrada),
          fechaHoraSalida: convertDateTimeFromServer(registroEntradaSalidaEntity.fechaHoraSalida),
          espacio: registroEntradaSalidaEntity?.espacio?.id,
          tarifa: registroEntradaSalidaEntity?.tarifa?.id,
          vehiculo: registroEntradaSalidaEntity?.vehiculo?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.registroEntradaSalida.home.createOrEditLabel" data-cy="RegistroEntradaSalidaCreateUpdateHeading">
            Crear o editar Registro Entrada Salida
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField name="id" required readOnly id="registro-entrada-salida-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                label="Fecha Hora Entrada"
                id="registro-entrada-salida-fechaHoraEntrada"
                name="fechaHoraEntrada"
                data-cy="fechaHoraEntrada"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Fecha Hora Salida"
                id="registro-entrada-salida-fechaHoraSalida"
                name="fechaHoraSalida"
                data-cy="fechaHoraSalida"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Monto Cobrado"
                id="registro-entrada-salida-montoCobrado"
                name="montoCobrado"
                data-cy="montoCobrado"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField id="registro-entrada-salida-espacio" name="espacio" data-cy="espacio" label="Espacio" type="select" required>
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
              <ValidatedField id="registro-entrada-salida-tarifa" name="tarifa" data-cy="tarifa" label="Tarifa" type="select" required>
                <option value="" key="0" />
                {tarifas
                  ? tarifas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombreTarifa}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="registro-entrada-salida-vehiculo"
                name="vehiculo"
                data-cy="vehiculo"
                label="Vehiculo"
                type="select"
                required
              >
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
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/registro-entrada-salida"
                replace
                variant="info"
              >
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

export default RegistroEntradaSalidaUpdate;
