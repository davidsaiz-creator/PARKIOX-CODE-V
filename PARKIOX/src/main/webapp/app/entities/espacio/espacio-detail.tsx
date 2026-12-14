import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './espacio.reducer';

export const EspacioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const espacioEntity = useAppSelector(state => state.espacio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="espacioDetailsHeading">Espacio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{espacioEntity.id}</dd>
          <dt>
            <span id="numero">Numero</span>
          </dt>
          <dd>{espacioEntity.numero}</dd>
          <dt>
            <span id="largo">Largo</span>
          </dt>
          <dd>{espacioEntity.largo}</dd>
          <dt>
            <span id="ancho">Ancho</span>
          </dt>
          <dd>{espacioEntity.ancho}</dd>
          <dt>
            <span id="alturaMaxima">Altura Maxima</span>
          </dt>
          <dd>{espacioEntity.alturaMaxima}</dd>
          <dt>
            <span id="tipoVehiculo">Tipo Vehiculo</span>
          </dt>
          <dd>{espacioEntity.tipoVehiculo}</dd>
          <dt>Sitio</dt>
          <dd>{espacioEntity.sitio ? espacioEntity.sitio.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/espacio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/espacio/${espacioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default EspacioDetail;
