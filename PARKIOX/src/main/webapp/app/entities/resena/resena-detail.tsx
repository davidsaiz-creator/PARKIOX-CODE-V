import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './resena.reducer';

export const ResenaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const resenaEntity = useAppSelector(state => state.resena.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="resenaDetailsHeading">Resena</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{resenaEntity.id}</dd>
          <dt>
            <span id="calificacion">Calificacion</span>
          </dt>
          <dd>{resenaEntity.calificacion}</dd>
          <dt>
            <span id="comentario">Comentario</span>
          </dt>
          <dd>{resenaEntity.comentario}</dd>
          <dt>
            <span id="creadoEn">Creado En</span>
          </dt>
          <dd>{resenaEntity.creadoEn ? <TextFormat value={resenaEntity.creadoEn} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>Reserva</dt>
          <dd>{resenaEntity.reserva ? resenaEntity.reserva.codigoReserva : ''}</dd>
          <dt>Sitio</dt>
          <dd>{resenaEntity.sitio ? resenaEntity.sitio.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/resena" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/resena/${resenaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default ResenaDetail;
