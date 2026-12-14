import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCuentas } from 'app/entities/cuenta/cuenta.reducer';
import { getEntities as getVehiculos } from 'app/entities/vehiculo/vehiculo.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './cuenta-vehiculo.reducer';

export const CuentaVehiculoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const cuentas = useAppSelector(state => state.cuenta.entities);
  const vehiculos = useAppSelector(state => state.vehiculo.entities);
  const cuentaVehiculoEntity = useAppSelector(state => state.cuentaVehiculo.entity);
  const loading = useAppSelector(state => state.cuentaVehiculo.loading);
  const updating = useAppSelector(state => state.cuentaVehiculo.updating);
  const updateSuccess = useAppSelector(state => state.cuentaVehiculo.updateSuccess);

  const handleClose = () => {
    navigate('/cuenta-vehiculo');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getCuentas({}));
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
    values.fechaRegistro = convertDateTimeToServer(values.fechaRegistro);

    const entity = {
      ...cuentaVehiculoEntity,
      ...values,
      cuenta: cuentas.find(it => it.id.toString() === values.cuenta?.toString()),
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
          fechaRegistro: displayDefaultDateTime(),
        }
      : {
          ...cuentaVehiculoEntity,
          fechaRegistro: convertDateTimeFromServer(cuentaVehiculoEntity.fechaRegistro),
          cuenta: cuentaVehiculoEntity?.cuenta?.id,
          vehiculo: cuentaVehiculoEntity?.vehiculo?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.cuentaVehiculo.home.createOrEditLabel" data-cy="CuentaVehiculoCreateUpdateHeading">
            Crear o editar Cuenta Vehiculo
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="cuenta-vehiculo-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Color"
                id="cuenta-vehiculo-color"
                name="color"
                data-cy="color"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 30, message: 'Este campo no puede superar más de 30 caracteres.' },
                }}
              />
              <ValidatedField
                label="Url Tarjeta Propiedad"
                id="cuenta-vehiculo-urlTarjetaPropiedad"
                name="urlTarjetaPropiedad"
                data-cy="urlTarjetaPropiedad"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Url Foto"
                id="cuenta-vehiculo-urlFoto"
                name="urlFoto"
                data-cy="urlFoto"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha Registro"
                id="cuenta-vehiculo-fechaRegistro"
                name="fechaRegistro"
                data-cy="fechaRegistro"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField id="cuenta-vehiculo-cuenta" name="cuenta" data-cy="cuenta" label="Cuenta" type="select" required>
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
              <ValidatedField id="cuenta-vehiculo-vehiculo" name="vehiculo" data-cy="vehiculo" label="Vehiculo" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/cuenta-vehiculo" replace variant="info">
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

export default CuentaVehiculoUpdate;
