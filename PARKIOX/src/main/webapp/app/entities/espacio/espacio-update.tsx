import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getSitios } from 'app/entities/sitio/sitio.reducer';
import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';

import { createEntity, getEntity, reset, updateEntity } from './espacio.reducer';

export const EspacioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const sitios = useAppSelector(state => state.sitio.entities);
  const espacioEntity = useAppSelector(state => state.espacio.entity);
  const loading = useAppSelector(state => state.espacio.loading);
  const updating = useAppSelector(state => state.espacio.updating);
  const updateSuccess = useAppSelector(state => state.espacio.updateSuccess);
  const tipoVehiculoValues = Object.keys(TipoVehiculo);

  const handleClose = () => {
    navigate(`/espacio${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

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
    if (values.largo !== undefined && typeof values.largo !== 'number') {
      values.largo = Number(values.largo);
    }
    if (values.ancho !== undefined && typeof values.ancho !== 'number') {
      values.ancho = Number(values.ancho);
    }
    if (values.alturaMaxima !== undefined && typeof values.alturaMaxima !== 'number') {
      values.alturaMaxima = Number(values.alturaMaxima);
    }

    const entity = {
      ...espacioEntity,
      ...values,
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
      ? {}
      : {
          tipoVehiculo: 'CARRO',
          ...espacioEntity,
          sitio: espacioEntity?.sitio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.espacio.home.createOrEditLabel" data-cy="EspacioCreateUpdateHeading">
            Crear o editar Espacio
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="espacio-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Numero"
                id="espacio-numero"
                name="numero"
                data-cy="numero"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 20, message: 'Este campo no puede superar más de 20 caracteres.' },
                }}
              />
              <ValidatedField label="Largo" id="espacio-largo" name="largo" data-cy="largo" type="text" />
              <ValidatedField label="Ancho" id="espacio-ancho" name="ancho" data-cy="ancho" type="text" />
              <ValidatedField label="Altura Maxima" id="espacio-alturaMaxima" name="alturaMaxima" data-cy="alturaMaxima" type="text" />
              <ValidatedField label="Tipo Vehiculo" id="espacio-tipoVehiculo" name="tipoVehiculo" data-cy="tipoVehiculo" type="select">
                {tipoVehiculoValues.map(tipoVehiculo => (
                  <option value={tipoVehiculo} key={tipoVehiculo}>
                    {tipoVehiculo}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField id="espacio-sitio" name="sitio" data-cy="sitio" label="Sitio" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/espacio" replace variant="info">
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

export default EspacioUpdate;
