import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getSitios } from 'app/entities/sitio/sitio.reducer';
import { getEntities as getUsuarios } from 'app/entities/usuario/usuario.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './favorito.reducer';

export const FavoritoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const sitios = useAppSelector(state => state.sitio.entities);
  const usuarios = useAppSelector(state => state.usuario.entities);
  const favoritoEntity = useAppSelector(state => state.favorito.entity);
  const loading = useAppSelector(state => state.favorito.loading);
  const updating = useAppSelector(state => state.favorito.updating);
  const updateSuccess = useAppSelector(state => state.favorito.updateSuccess);

  const handleClose = () => {
    navigate('/favorito');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getSitios({}));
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
    values.guardadoEn = convertDateTimeToServer(values.guardadoEn);

    const entity = {
      ...favoritoEntity,
      ...values,
      sitio: sitios.find(it => it.id.toString() === values.sitio?.toString()),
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
          guardadoEn: displayDefaultDateTime(),
        }
      : {
          ...favoritoEntity,
          guardadoEn: convertDateTimeFromServer(favoritoEntity.guardadoEn),
          sitio: favoritoEntity?.sitio?.id,
          usuario: favoritoEntity?.usuario?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.favorito.home.createOrEditLabel" data-cy="FavoritoCreateUpdateHeading">
            Crear o editar Favorito
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="favorito-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Guardado En"
                id="favorito-guardadoEn"
                name="guardadoEn"
                data-cy="guardadoEn"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField id="favorito-sitio" name="sitio" data-cy="sitio" label="Sitio" type="select" required>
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
              <ValidatedField id="favorito-usuario" name="usuario" data-cy="usuario" label="Usuario" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/favorito" replace variant="info">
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

export default FavoritoUpdate;
