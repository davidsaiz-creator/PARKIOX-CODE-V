import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './foto-espacio.reducer';

export const FotoEspacioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const fotoEspacioEntity = useAppSelector(state => state.fotoEspacio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="fotoEspacioDetailsHeading">Foto Espacio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{fotoEspacioEntity.id}</dd>
          <dt>
            <span id="urlFoto">Url Foto</span>
          </dt>
          <dd>{fotoEspacioEntity.urlFoto}</dd>
          <dt>
            <span id="fechaSubida">Fecha Subida</span>
          </dt>
          <dd>
            {fotoEspacioEntity.fechaSubida ? (
              <TextFormat value={fotoEspacioEntity.fechaSubida} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Espacio</dt>
          <dd>{fotoEspacioEntity.espacio ? fotoEspacioEntity.espacio.numero : ''}</dd>
        </dl>
        <Button as={Link as any} to="/foto-espacio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/foto-espacio/${fotoEspacioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default FotoEspacioDetail;
