import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './pago.reducer';

export const PagoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const pagoEntity = useAppSelector(state => state.pago.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="pagoDetailsHeading">Pago</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{pagoEntity.id}</dd>
          <dt>
            <span id="monto">Monto</span>
          </dt>
          <dd>{pagoEntity.monto}</dd>
          <dt>
            <span id="metodoPago">Metodo Pago</span>
          </dt>
          <dd>{pagoEntity.metodoPago}</dd>
          <dt>
            <span id="estadoPago">Estado Pago</span>
          </dt>
          <dd>{pagoEntity.estadoPago}</dd>
          <dt>
            <span id="referenciaExterna">Referencia Externa</span>
          </dt>
          <dd>{pagoEntity.referenciaExterna}</dd>
          <dt>
            <span id="fechaDeCreacion">Fecha De Creacion</span>
          </dt>
          <dd>
            {pagoEntity.fechaDeCreacion ? <TextFormat value={pagoEntity.fechaDeCreacion} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="procesadoEn">Procesado En</span>
          </dt>
          <dd>{pagoEntity.procesadoEn ? <TextFormat value={pagoEntity.procesadoEn} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="comprobanteUrl">Comprobante Url</span>
          </dt>
          <dd>{pagoEntity.comprobanteUrl}</dd>
          <dt>Reserva</dt>
          <dd>{pagoEntity.reserva ? pagoEntity.reserva.codigoReserva : ''}</dd>
        </dl>
        <Button as={Link as any} to="/pago" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/pago/${pagoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default PagoDetail;
