import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './usuario.reducer';

export const UsuarioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const usuarioEntity = useAppSelector(state => state.usuario.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="usuarioDetailsHeading">Usuario</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{usuarioEntity.id}</dd>
          <dt>
            <span id="email">Email</span>
          </dt>
          <dd>{usuarioEntity.email}</dd>
          <dt>
            <span id="password">Password</span>
          </dt>
          <dd>{usuarioEntity.password}</dd>
          <dt>
            <span id="rol">Rol</span>
          </dt>
          <dd>{usuarioEntity.rol}</dd>
          <dt>
            <span id="fechaCreacion">Fecha Creacion</span>
          </dt>
          <dd>
            {usuarioEntity.fechaCreacion ? <TextFormat value={usuarioEntity.fechaCreacion} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
        </dl>
        <Button as={Link as any} to="/usuario" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/usuario/${usuarioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default UsuarioDetail;
