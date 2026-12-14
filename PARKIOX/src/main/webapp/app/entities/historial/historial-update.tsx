import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getRegistroEntradaSalidas } from 'app/entities/registro-entrada-salida/registro-entrada-salida.reducer';
import { getEntities as getReservas } from 'app/entities/reserva/reserva.reducer';
import { getEntities as getUsuarios } from 'app/entities/usuario/usuario.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './historial.reducer';

export const HistorialUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const registroEntradaSalidas = useAppSelector(state => state.registroEntradaSalida.entities);
  const reservas = useAppSelector(state => state.reserva.entities);
  const usuarios = useAppSelector(state => state.usuario.entities);
  const historialEntity = useAppSelector(state => state.historial.entity);
  const loading = useAppSelector(state => state.historial.loading);
  const updating = useAppSelector(state => state.historial.updating);
  const updateSuccess = useAppSelector(state => state.historial.updateSuccess);

  const handleClose = () => {
    navigate(`/historial${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getRegistroEntradaSalidas({}));
    dispatch(getReservas({}));
    dispatch(getUsuarios({}));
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
    values.creadoEn = convertDateTimeToServer(values.creadoEn);
    values.entradaReal = convertDateTimeToServer(values.entradaReal);
    values.salidaReal = convertDateTimeToServer(values.salidaReal);

    const entity = {
      ...historialEntity,
      ...values,
      registroEntradaSalida: registroEntradaSalidas.find(it => it.id.toString() === values.registroEntradaSalida?.toString()),
      reserva: reservas.find(it => it.id.toString() === values.reserva?.toString()),
      usuario: usuarios.find(it => it.id.toString() === values.usuario?.toString()),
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
          creadoEn: displayDefaultDateTime(),
          entradaReal: displayDefaultDateTime(),
          salidaReal: displayDefaultDateTime(),
        }
      : {
          ...historialEntity,
          creadoEn: convertDateTimeFromServer(historialEntity.creadoEn),
          entradaReal: convertDateTimeFromServer(historialEntity.entradaReal),
          salidaReal: convertDateTimeFromServer(historialEntity.salidaReal),
          registroEntradaSalida: historialEntity?.registroEntradaSalida?.id,
          reserva: historialEntity?.reserva?.id,
          usuario: historialEntity?.usuario?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.historial.home.createOrEditLabel" data-cy="HistorialCreateUpdateHeading">
            Crear o editar Historial
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="historial-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Creado En"
                id="historial-creadoEn"
                name="creadoEn"
                data-cy="creadoEn"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Entrada Real"
                id="historial-entradaReal"
                name="entradaReal"
                data-cy="entradaReal"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Salida Real"
                id="historial-salidaReal"
                name="salidaReal"
                data-cy="salidaReal"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Metodo Acceso"
                id="historial-metodoAcceso"
                name="metodoAcceso"
                data-cy="metodoAcceso"
                type="text"
                validate={{
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Observaciones"
                id="historial-observaciones"
                name="observaciones"
                data-cy="observaciones"
                type="text"
                validate={{
                  maxLength: { value: 500, message: 'Este campo no puede superar más de 500 caracteres.' },
                }}
              />
              <ValidatedField
                id="historial-registroEntradaSalida"
                name="registroEntradaSalida"
                data-cy="registroEntradaSalida"
                label="Registro Entrada Salida"
                type="select"
                required
              >
                <option value="" key="0" />
                {registroEntradaSalidas
                  ? registroEntradaSalidas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="historial-reserva" name="reserva" data-cy="reserva" label="Reserva" type="select" required>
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
              <ValidatedField id="historial-usuario" name="usuario" data-cy="usuario" label="Usuario" type="select" required>
                <option value="" key="0" />
                {usuarios
                  ? usuarios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.email}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/historial" replace variant="info">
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

export default HistorialUpdate;
