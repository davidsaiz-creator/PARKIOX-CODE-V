import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './cuenta-vehiculo.reducer';

export const CuentaVehiculoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const cuentaVehiculoEntity = useAppSelector(state => state.cuentaVehiculo.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="cuentaVehiculoDetailsHeading">Cuenta Vehiculo</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{cuentaVehiculoEntity.id}</dd>
          <dt>
            <span id="color">Color</span>
          </dt>
          <dd>{cuentaVehiculoEntity.color}</dd>
          <dt>
            <span id="urlTarjetaPropiedad">Url Tarjeta Propiedad</span>
          </dt>
          <dd>{cuentaVehiculoEntity.urlTarjetaPropiedad}</dd>
          <dt>
            <span id="urlFoto">Url Foto</span>
          </dt>
          <dd>{cuentaVehiculoEntity.urlFoto}</dd>
          <dt>
            <span id="fechaRegistro">Fecha Registro</span>
          </dt>
          <dd>
            {cuentaVehiculoEntity.fechaRegistro ? (
              <TextFormat value={cuentaVehiculoEntity.fechaRegistro} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>Cuenta</dt>
          <dd>{cuentaVehiculoEntity.cuenta ? cuentaVehiculoEntity.cuenta.numeroDocumento : ''}</dd>
          <dt>Vehiculo</dt>
          <dd>{cuentaVehiculoEntity.vehiculo ? cuentaVehiculoEntity.vehiculo.placa : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cuenta-vehiculo" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/cuenta-vehiculo/${cuentaVehiculoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CuentaVehiculoDetail;
