import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './foto-sitio.reducer';

export const FotoSitioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const fotoSitioEntity = useAppSelector(state => state.fotoSitio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="fotoSitioDetailsHeading">Foto Sitio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{fotoSitioEntity.id}</dd>
          <dt>
            <span id="urlFoto">Url Foto</span>
          </dt>
          <dd>{fotoSitioEntity.urlFoto}</dd>
          <dt>
            <span id="fechaSubida">Fecha Subida</span>
          </dt>
          <dd>
            {fotoSitioEntity.fechaSubida ? <TextFormat value={fotoSitioEntity.fechaSubida} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>Sitio</dt>
          <dd>{fotoSitioEntity.sitio ? fotoSitioEntity.sitio.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/foto-sitio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/foto-sitio/${fotoSitioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default FotoSitioDetail;
