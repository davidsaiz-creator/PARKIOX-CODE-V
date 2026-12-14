import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './favorito.reducer';

export const FavoritoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const favoritoEntity = useAppSelector(state => state.favorito.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="favoritoDetailsHeading">Favorito</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{favoritoEntity.id}</dd>
          <dt>
            <span id="guardadoEn">Guardado En</span>
          </dt>
          <dd>
            {favoritoEntity.guardadoEn ? <TextFormat value={favoritoEntity.guardadoEn} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>Sitio</dt>
          <dd>{favoritoEntity.sitio ? favoritoEntity.sitio.nombre : ''}</dd>
          <dt>Usuario</dt>
          <dd>{favoritoEntity.usuario ? favoritoEntity.usuario.email : ''}</dd>
        </dl>
        <Button as={Link as any} to="/favorito" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/favorito/${favoritoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default FavoritoDetail;
