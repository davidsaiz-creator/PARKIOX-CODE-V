import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tarifa.reducer';

export const TarifaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tarifaEntity = useAppSelector(state => state.tarifa.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tarifaDetailsHeading">Tarifa</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tarifaEntity.id}</dd>
          <dt>
            <span id="nombreTarifa">Nombre Tarifa</span>
          </dt>
          <dd>{tarifaEntity.nombreTarifa}</dd>
          <dt>
            <span id="descripcion">Descripcion</span>
          </dt>
          <dd>{tarifaEntity.descripcion}</dd>
          <dt>
            <span id="valor">Valor</span>
          </dt>
          <dd>{tarifaEntity.valor}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{tarifaEntity.estado}</dd>
          <dt>
            <span id="tipoVehiculo">Tipo Vehiculo</span>
          </dt>
          <dd>{tarifaEntity.tipoVehiculo}</dd>
          <dt>Sitio</dt>
          <dd>{tarifaEntity.sitio ? tarifaEntity.sitio.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tarifa" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tarifa/${tarifaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TarifaDetail;
