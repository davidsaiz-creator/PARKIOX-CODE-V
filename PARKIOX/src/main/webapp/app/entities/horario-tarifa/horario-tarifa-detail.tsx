import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './horario-tarifa.reducer';

export const HorarioTarifaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const horarioTarifaEntity = useAppSelector(state => state.horarioTarifa.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="horarioTarifaDetailsHeading">Horario Tarifa</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{horarioTarifaEntity.id}</dd>
          <dt>
            <span id="diaSemana">Dia Semana</span>
          </dt>
          <dd>{horarioTarifaEntity.diaSemana}</dd>
          <dt>
            <span id="horaInicio">Hora Inicio</span>
          </dt>
          <dd>{horarioTarifaEntity.horaInicio}</dd>
          <dt>
            <span id="horaFin">Hora Fin</span>
          </dt>
          <dd>{horarioTarifaEntity.horaFin}</dd>
          <dt>Tarifa</dt>
          <dd>{horarioTarifaEntity.tarifa ? horarioTarifaEntity.tarifa.nombreTarifa : ''}</dd>
        </dl>
        <Button as={Link as any} to="/horario-tarifa" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/horario-tarifa/${horarioTarifaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default HorarioTarifaDetail;
