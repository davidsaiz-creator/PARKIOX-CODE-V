import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './sitio.reducer';

export const SitioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const sitioEntity = useAppSelector(state => state.sitio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="sitioDetailsHeading">Sitio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{sitioEntity.id}</dd>
          <dt>
            <span id="nombre">Nombre</span>
          </dt>
          <dd>{sitioEntity.nombre}</dd>
          <dt>
            <span id="direccion">Direccion</span>
          </dt>
          <dd>{sitioEntity.direccion}</dd>
          <dt>
            <span id="telefono">Telefono</span>
          </dt>
          <dd>{sitioEntity.telefono}</dd>
          <dt>
            <span id="horarioApertura">Horario Apertura</span>
          </dt>
          <dd>{sitioEntity.horarioApertura}</dd>
          <dt>
            <span id="horarioCierre">Horario Cierre</span>
          </dt>
          <dd>{sitioEntity.horarioCierre}</dd>
          <dt>
            <span id="descripcion">Descripcion</span>
          </dt>
          <dd>{sitioEntity.descripcion}</dd>
          <dt>
            <span id="urlCertificadoCtl">Url Certificado Ctl</span>
          </dt>
          <dd>{sitioEntity.urlCertificadoCtl}</dd>
        </dl>
        <Button as={Link as any} to="/sitio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/sitio/${sitioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default SitioDetail;
