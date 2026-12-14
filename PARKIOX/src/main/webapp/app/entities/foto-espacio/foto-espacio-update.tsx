import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getEspacios } from 'app/entities/espacio/espacio.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './foto-espacio.reducer';

export const FotoEspacioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const espacios = useAppSelector(state => state.espacio.entities);
  const fotoEspacioEntity = useAppSelector(state => state.fotoEspacio.entity);
  const loading = useAppSelector(state => state.fotoEspacio.loading);
  const updating = useAppSelector(state => state.fotoEspacio.updating);
  const updateSuccess = useAppSelector(state => state.fotoEspacio.updateSuccess);

  const handleClose = () => {
    navigate('/foto-espacio');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getEspacios({}));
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
    values.fechaSubida = convertDateTimeToServer(values.fechaSubida);

    const entity = {
      ...fotoEspacioEntity,
      ...values,
      espacio: espacios.find(it => it.id.toString() === values.espacio?.toString()),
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
          fechaSubida: displayDefaultDateTime(),
        }
      : {
          ...fotoEspacioEntity,
          fechaSubida: convertDateTimeFromServer(fotoEspacioEntity.fechaSubida),
          espacio: fotoEspacioEntity?.espacio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="parkioxApp.fotoEspacio.home.createOrEditLabel" data-cy="FotoEspacioCreateUpdateHeading">
            Crear o editar Foto Espacio
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="foto-espacio-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Url Foto"
                id="foto-espacio-urlFoto"
                name="urlFoto"
                data-cy="urlFoto"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Fecha Subida"
                id="foto-espacio-fechaSubida"
                name="fechaSubida"
                data-cy="fechaSubida"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField id="foto-espacio-espacio" name="espacio" data-cy="espacio" label="Espacio" type="select" required>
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/foto-espacio" replace variant="info">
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

export default FotoEspacioUpdate;
