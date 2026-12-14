import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getTarifas } from 'app/entities/tarifa/tarifa.reducer';
import { DiaSemana } from 'app/shared/model/enumerations/dia-semana.model';

import { createEntity, getEntity, reset, updateEntity } from './horario-tarifa.reducer';

export const HorarioTarifaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tarifas = useAppSelector(state => state.tarifa.entities);
  const horarioTarifaEntity = useAppSelector(state => state.horarioTarifa.entity);
  const loading = useAppSelector(state => state.horarioTarifa.loading);
  const updating = useAppSelector(state => state.horarioTarifa.updating);
  const updateSuccess = useAppSelector(state => state.horarioTarifa.updateSuccess);
  const diaSemanaValues = Object.keys(DiaSemana);

  const handleClose = () => {
    navigate('/horario-tarifa');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTarifas({}));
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

    const entity = {
      ...horarioTarifaEntity,
      ...values,
      tarifa: tarifas.find(it => it.id.toString() === values.tarifa?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          diaSemana: 'LUNES',
          ...horarioTarifaEntity,
          tarifa: horarioTarifaEntity?.tarifa?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.horarioTarifa.home.createOrEditLabel" data-cy="HorarioTarifaCreateUpdateHeading">
            Crear o editar Horario Tarifa
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="horario-tarifa-id" label="ID" validate={{ required: true }} />}
              <ValidatedField label="Dia Semana" id="horario-tarifa-diaSemana" name="diaSemana" data-cy="diaSemana" type="select">
                {diaSemanaValues.map(diaSemana => (
                  <option value={diaSemana} key={diaSemana}>
                    {diaSemana}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Hora Inicio"
                id="horario-tarifa-horaInicio"
                name="horaInicio"
                data-cy="horaInicio"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Hora Fin"
                id="horario-tarifa-horaFin"
                name="horaFin"
                data-cy="horaFin"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField id="horario-tarifa-tarifa" name="tarifa" data-cy="tarifa" label="Tarifa" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/horario-tarifa" replace variant="info">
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

export default HorarioTarifaUpdate;
