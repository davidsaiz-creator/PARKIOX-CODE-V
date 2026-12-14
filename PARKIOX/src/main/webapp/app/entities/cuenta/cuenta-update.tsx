import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getUsuarios } from 'app/entities/usuario/usuario.reducer';
import { TipoDocumento } from 'app/shared/model/enumerations/tipo-documento.model';

import { createEntity, getEntity, reset, updateEntity } from './cuenta.reducer';

export const CuentaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const usuarios = useAppSelector(state => state.usuario.entities);
  const cuentaEntity = useAppSelector(state => state.cuenta.entity);
  const loading = useAppSelector(state => state.cuenta.loading);
  const updating = useAppSelector(state => state.cuenta.updating);
  const updateSuccess = useAppSelector(state => state.cuenta.updateSuccess);
  const tipoDocumentoValues = Object.keys(TipoDocumento);

  const handleClose = () => {
    navigate('/cuenta');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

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

    const entity = {
      ...cuentaEntity,
      ...values,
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
      ? {}
      : {
          tipoDocumento: 'CEDULA',
          ...cuentaEntity,
          usuario: cuentaEntity?.usuario?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.cuenta.home.createOrEditLabel" data-cy="CuentaCreateUpdateHeading">
            Crear o editar Cuenta
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="cuenta-id" label="ID" validate={{ required: true }} />}
              <ValidatedField label="Tipo Documento" id="cuenta-tipoDocumento" name="tipoDocumento" data-cy="tipoDocumento" type="select">
                {tipoDocumentoValues.map(tipoDocumento => (
                  <option value={tipoDocumento} key={tipoDocumento}>
                    {tipoDocumento}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Numero Documento"
                id="cuenta-numeroDocumento"
                name="numeroDocumento"
                data-cy="numeroDocumento"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 20, message: 'Este campo no puede superar más de 20 caracteres.' },
                }}
              />
              <ValidatedField
                label="Primer Nombre"
                id="cuenta-primerNombre"
                name="primerNombre"
                data-cy="primerNombre"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Segundo Nombre"
                id="cuenta-segundoNombre"
                name="segundoNombre"
                data-cy="segundoNombre"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Primer Apellido"
                id="cuenta-primerApellido"
                name="primerApellido"
                data-cy="primerApellido"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Segundo Apellido"
                id="cuenta-segundoApellido"
                name="segundoApellido"
                data-cy="segundoApellido"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Telefono"
                id="cuenta-telefono"
                name="telefono"
                data-cy="telefono"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 20, message: 'Este campo no puede superar más de 20 caracteres.' },
                }}
              />
              <ValidatedField
                label="Imagen Perfil"
                id="cuenta-imagenPerfil"
                name="imagenPerfil"
                data-cy="imagenPerfil"
                type="text"
                validate={{
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField id="cuenta-usuario" name="usuario" data-cy="usuario" label="Usuario" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/cuenta" replace variant="info">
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

export default CuentaUpdate;
