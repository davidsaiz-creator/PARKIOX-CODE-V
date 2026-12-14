import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { getSortState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overrideSortStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC } from 'app/shared/util/pagination.constants';

import { getEntities } from './cuenta.reducer';

export const Cuenta = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [sortState, setSortState] = useState(overrideSortStateWithQueryParams(getSortState(pageLocation, 'id'), pageLocation.search));

  const cuentaList = useAppSelector(state => state.cuenta.entities);
  const loading = useAppSelector(state => state.cuenta.loading);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        sort: `${sortState.sort},${sortState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?sort=${sortState.sort},${sortState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [sortState.order, sortState.sort]);

  const sort = p => () => {
    setSortState({
      ...sortState,
      order: sortState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = sortState.sort;
    const { order } = sortState;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="cuenta-heading" data-cy="CuentaHeading">
        Cuentas
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/cuenta/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Cuenta
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {cuentaList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('tipoDocumento')}>
                  Tipo Documento <FontAwesomeIcon icon={getSortIconByFieldName('tipoDocumento')} />
                </th>
                <th className="hand" onClick={sort('numeroDocumento')}>
                  Numero Documento <FontAwesomeIcon icon={getSortIconByFieldName('numeroDocumento')} />
                </th>
                <th className="hand" onClick={sort('primerNombre')}>
                  Primer Nombre <FontAwesomeIcon icon={getSortIconByFieldName('primerNombre')} />
                </th>
                <th className="hand" onClick={sort('segundoNombre')}>
                  Segundo Nombre <FontAwesomeIcon icon={getSortIconByFieldName('segundoNombre')} />
                </th>
                <th className="hand" onClick={sort('primerApellido')}>
                  Primer Apellido <FontAwesomeIcon icon={getSortIconByFieldName('primerApellido')} />
                </th>
                <th className="hand" onClick={sort('segundoApellido')}>
                  Segundo Apellido <FontAwesomeIcon icon={getSortIconByFieldName('segundoApellido')} />
                </th>
                <th className="hand" onClick={sort('telefono')}>
                  Telefono <FontAwesomeIcon icon={getSortIconByFieldName('telefono')} />
                </th>
                <th className="hand" onClick={sort('imagenPerfil')}>
                  Imagen Perfil <FontAwesomeIcon icon={getSortIconByFieldName('imagenPerfil')} />
                </th>
                <th>
                  Usuario <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {cuentaList.map(cuenta => (
                <tr key={`entity-${cuenta.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/cuenta/${cuenta.id}`} variant="link" size="sm">
                      {cuenta.id}
                    </Button>
                  </td>
                  <td>{cuenta.tipoDocumento}</td>
                  <td>{cuenta.numeroDocumento}</td>
                  <td>{cuenta.primerNombre}</td>
                  <td>{cuenta.segundoNombre}</td>
                  <td>{cuenta.primerApellido}</td>
                  <td>{cuenta.segundoApellido}</td>
                  <td>{cuenta.telefono}</td>
                  <td>{cuenta.imagenPerfil}</td>
                  <td>{cuenta.usuario ? <Link to={`/usuario/${cuenta.usuario.id}`}>{cuenta.usuario.email}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/cuenta/${cuenta.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button as={Link as any} to={`/cuenta/${cuenta.id}/edit`} variant="primary" size="sm" data-cy="entityEditButton">
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() => (globalThis.location.href = `/cuenta/${cuenta.id}/delete`)}
                        variant="danger"
                        size="sm"
                        data-cy="entityDeleteButton"
                      >
                        <FontAwesomeIcon icon="trash" /> <span className="d-none d-md-inline">Eliminar</span>
                      </Button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && <div className="alert alert-warning">Ningún Cuentas encontrado</div>
        )}
      </div>
    </div>
  );
};

export default Cuenta;
