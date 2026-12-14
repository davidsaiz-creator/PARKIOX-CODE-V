import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './registro-entrada-salida.reducer';

export const RegistroEntradaSalidaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const registroEntradaSalidaEntity = useAppSelector(state => state.registroEntradaSalida.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="registroEntradaSalidaDetailsHeading">Registro Entrada Salida</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{registroEntradaSalidaEntity.id}</dd>
          <dt>
            <span id="fechaHoraEntrada">Fecha Hora Entrada</span>
          </dt>
          <dd>
            {registroEntradaSalidaEntity.fechaHoraEntrada ? (
              <TextFormat value={registroEntradaSalidaEntity.fechaHoraEntrada} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="fechaHoraSalida">Fecha Hora Salida</span>
          </dt>
          <dd>
            {registroEntradaSalidaEntity.fechaHoraSalida ? (
              <TextFormat value={registroEntradaSalidaEntity.fechaHoraSalida} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="montoCobrado">Monto Cobrado</span>
          </dt>
          <dd>{registroEntradaSalidaEntity.montoCobrado}</dd>
          <dt>Espacio</dt>
          <dd>{registroEntradaSalidaEntity.espacio ? registroEntradaSalidaEntity.espacio.numero : ''}</dd>
          <dt>Tarifa</dt>
          <dd>{registroEntradaSalidaEntity.tarifa ? registroEntradaSalidaEntity.tarifa.nombreTarifa : ''}</dd>
          <dt>Vehiculo</dt>
          <dd>{registroEntradaSalidaEntity.vehiculo ? registroEntradaSalidaEntity.vehiculo.placa : ''}</dd>
        </dl>
        <Button as={Link as any} to="/registro-entrada-salida" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/registro-entrada-salida/${registroEntradaSalidaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default RegistroEntradaSalidaDetail;
