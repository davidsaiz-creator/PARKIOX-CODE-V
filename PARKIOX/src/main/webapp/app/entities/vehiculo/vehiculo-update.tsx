import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';

import { createEntity, getEntity, reset, updateEntity } from './vehiculo.reducer';

export const VehiculoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const vehiculoEntity = useAppSelector(state => state.vehiculo.entity);
  const loading = useAppSelector(state => state.vehiculo.loading);
  const updating = useAppSelector(state => state.vehiculo.updating);
  const updateSuccess = useAppSelector(state => state.vehiculo.updateSuccess);
  const tipoVehiculoValues = Object.keys(TipoVehiculo);

  const handleClose = () => {
    navigate('/vehiculo');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }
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
      ...vehiculoEntity,
      ...values,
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
          ...vehiculoEntity,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.vehiculo.home.createOrEditLabel" data-cy="VehiculoCreateUpdateHeading">
            Crear o editar Vehiculo
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="vehiculo-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Placa"
                id="vehiculo-placa"
                name="placa"
                data-cy="placa"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 10, message: 'Este campo no puede superar más de 10 caracteres.' },
                }}
              />
              <ValidatedField
                label="Marca"
                id="vehiculo-marca"
                name="marca"
                data-cy="marca"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Modelo"
                id="vehiculo-modelo"
                name="modelo"
                data-cy="modelo"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField label="Tipo Vehiculo" id="vehiculo-tipoVehiculo" name="tipoVehiculo" data-cy="tipoVehiculo" type="select">
                {tipoVehiculoValues.map(tipoVehiculo => (
                  <option value={tipoVehiculo} key={tipoVehiculo}>
                    {tipoVehiculo}
                  </option>
                ))}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/vehiculo" replace variant="info">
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

export default VehiculoUpdate;
