import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getSitios } from 'app/entities/sitio/sitio.reducer';
import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';

import { createEntity, getEntity, reset, updateEntity } from './tarifa.reducer';

export const TarifaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const sitios = useAppSelector(state => state.sitio.entities);
  const tarifaEntity = useAppSelector(state => state.tarifa.entity);
  const loading = useAppSelector(state => state.tarifa.loading);
  const updating = useAppSelector(state => state.tarifa.updating);
  const updateSuccess = useAppSelector(state => state.tarifa.updateSuccess);
  const tipoVehiculoValues = Object.keys(TipoVehiculo);

  const handleClose = () => {
    navigate('/tarifa');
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
    if (values.valor !== undefined && typeof values.valor !== 'number') {
      values.valor = Number(values.valor);
    }

    const entity = {
      ...tarifaEntity,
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
          ...tarifaEntity,
          sitio: tarifaEntity?.sitio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.tarifa.home.createOrEditLabel" data-cy="TarifaCreateUpdateHeading">
            Crear o editar Tarifa
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="tarifa-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Nombre Tarifa"
                id="tarifa-nombreTarifa"
                name="nombreTarifa"
                data-cy="nombreTarifa"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Descripcion"
                id="tarifa-descripcion"
                name="descripcion"
                data-cy="descripcion"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Valor"
                id="tarifa-valor"
                name="valor"
                data-cy="valor"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Estado"
                id="tarifa-estado"
                name="estado"
                data-cy="estado"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 20, message: 'Este campo no puede superar más de 20 caracteres.' },
                }}
              />
              <ValidatedField label="Tipo Vehiculo" id="tarifa-tipoVehiculo" name="tipoVehiculo" data-cy="tipoVehiculo" type="select">
                {tipoVehiculoValues.map(tipoVehiculo => (
                  <option value={tipoVehiculo} key={tipoVehiculo}>
                    {tipoVehiculo}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField id="tarifa-sitio" name="sitio" data-cy="sitio" label="Sitio" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/tarifa" replace variant="info">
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

export default TarifaUpdate;
