import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getReservas } from 'app/entities/reserva/reserva.reducer';
import { getEntities as getSitios } from 'app/entities/sitio/sitio.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './resena.reducer';

export const ResenaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const reservas = useAppSelector(state => state.reserva.entities);
  const sitios = useAppSelector(state => state.sitio.entities);
  const resenaEntity = useAppSelector(state => state.resena.entity);
  const loading = useAppSelector(state => state.resena.loading);
  const updating = useAppSelector(state => state.resena.updating);
  const updateSuccess = useAppSelector(state => state.resena.updateSuccess);

  const handleClose = () => {
    navigate(`/resena${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getReservas({}));
    dispatch(getSitios({}));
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
    if (values.calificacion !== undefined && typeof values.calificacion !== 'number') {
      values.calificacion = Number(values.calificacion);
    }
    values.creadoEn = convertDateTimeToServer(values.creadoEn);

    const entity = {
      ...resenaEntity,
      ...values,
      reserva: reservas.find(it => it.id.toString() === values.reserva?.toString()),
      sitio: sitios.find(it => it.id.toString() === values.sitio?.toString()),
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
        }
      : {
          ...resenaEntity,
          creadoEn: convertDateTimeFromServer(resenaEntity.creadoEn),
          reserva: resenaEntity?.reserva?.id,
          sitio: resenaEntity?.sitio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.resena.home.createOrEditLabel" data-cy="ResenaCreateUpdateHeading">
            Crear o editar Resena
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="resena-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Calificacion"
                id="resena-calificacion"
                name="calificacion"
                data-cy="calificacion"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  min: { value: 1, message: 'Este campo debe ser mayor que 1.' },
                  max: { value: 5, message: 'Este campo no puede ser mayor que 5.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Comentario"
                id="resena-comentario"
                name="comentario"
                data-cy="comentario"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 500, message: 'Este campo no puede superar más de 500 caracteres.' },
                }}
              />
              <ValidatedField
                label="Creado En"
                id="resena-creadoEn"
                name="creadoEn"
                data-cy="creadoEn"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField id="resena-reserva" name="reserva" data-cy="reserva" label="Reserva" type="select" required>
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
              <ValidatedField id="resena-sitio" name="sitio" data-cy="sitio" label="Sitio" type="select" required>
                <option value="" key="0" />
                {sitios
                  ? sitios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/resena" replace variant="info">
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

export default ResenaUpdate;
