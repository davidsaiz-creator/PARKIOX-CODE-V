import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './reserva.reducer';

export const ReservaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const reservaEntity = useAppSelector(state => state.reserva.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="reservaDetailsHeading">Reserva</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{reservaEntity.id}</dd>
          <dt>
            <span id="codigoReserva">Codigo Reserva</span>
          </dt>
          <dd>{reservaEntity.codigoReserva}</dd>
          <dt>
            <span id="fechaReserva">Fecha Reserva</span>
          </dt>
          <dd>
            {reservaEntity.fechaReserva ? <TextFormat value={reservaEntity.fechaReserva} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="fechaInicio">Fecha Inicio</span>
          </dt>
          <dd>
            {reservaEntity.fechaInicio ? <TextFormat value={reservaEntity.fechaInicio} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="fechaFin">Fecha Fin</span>
          </dt>
          <dd>{reservaEntity.fechaFin ? <TextFormat value={reservaEntity.fechaFin} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="valorTotal">Valor Total</span>
          </dt>
          <dd>{reservaEntity.valorTotal}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{reservaEntity.estado}</dd>
          <dt>
            <span id="observaciones">Observaciones</span>
          </dt>
          <dd>{reservaEntity.observaciones}</dd>
          <dt>
            <span id="fechaCancelacion">Fecha Cancelacion</span>
          </dt>
          <dd>
            {reservaEntity.fechaCancelacion ? (
              <TextFormat value={reservaEntity.fechaCancelacion} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Cuenta</dt>
          <dd>{reservaEntity.cuenta ? reservaEntity.cuenta.numeroDocumento : ''}</dd>
          <dt>Vehiculo</dt>
          <dd>{reservaEntity.vehiculo ? reservaEntity.vehiculo.placa : ''}</dd>
          <dt>Espacio</dt>
          <dd>{reservaEntity.espacio ? reservaEntity.espacio.numero : ''}</dd>
        </dl>
        <Button as={Link as any} to="/reserva" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/reserva/${reservaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default ReservaDetail;
