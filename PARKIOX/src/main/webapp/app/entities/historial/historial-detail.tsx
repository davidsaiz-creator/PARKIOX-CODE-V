import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './historial.reducer';

export const HistorialDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const historialEntity = useAppSelector(state => state.historial.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="historialDetailsHeading">Historial</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{historialEntity.id}</dd>
          <dt>
            <span id="creadoEn">Creado En</span>
          </dt>
          <dd>{historialEntity.creadoEn ? <TextFormat value={historialEntity.creadoEn} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="entradaReal">Entrada Real</span>
          </dt>
          <dd>
            {historialEntity.entradaReal ? <TextFormat value={historialEntity.entradaReal} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="salidaReal">Salida Real</span>
          </dt>
          <dd>
            {historialEntity.salidaReal ? <TextFormat value={historialEntity.salidaReal} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="metodoAcceso">Metodo Acceso</span>
          </dt>
          <dd>{historialEntity.metodoAcceso}</dd>
          <dt>
            <span id="observaciones">Observaciones</span>
          </dt>
          <dd>{historialEntity.observaciones}</dd>
          <dt>Registro Entrada Salida</dt>
          <dd>{historialEntity.registroEntradaSalida ? historialEntity.registroEntradaSalida.id : ''}</dd>
          <dt>Reserva</dt>
          <dd>{historialEntity.reserva ? historialEntity.reserva.codigoReserva : ''}</dd>
          <dt>Usuario</dt>
          <dd>{historialEntity.usuario ? historialEntity.usuario.email : ''}</dd>
        </dl>
        <Button as={Link as any} to="/historial" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/historial/${historialEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default HistorialDetail;
