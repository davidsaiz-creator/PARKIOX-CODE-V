import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './vehiculo.reducer';

export const VehiculoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const vehiculoEntity = useAppSelector(state => state.vehiculo.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="vehiculoDetailsHeading">Vehiculo</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{vehiculoEntity.id}</dd>
          <dt>
            <span id="placa">Placa</span>
          </dt>
          <dd>{vehiculoEntity.placa}</dd>
          <dt>
            <span id="marca">Marca</span>
          </dt>
          <dd>{vehiculoEntity.marca}</dd>
          <dt>
            <span id="modelo">Modelo</span>
          </dt>
          <dd>{vehiculoEntity.modelo}</dd>
          <dt>
            <span id="tipoVehiculo">Tipo Vehiculo</span>
          </dt>
          <dd>{vehiculoEntity.tipoVehiculo}</dd>
        </dl>
        <Button as={Link as any} to="/vehiculo" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/vehiculo/${vehiculoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default VehiculoDetail;
