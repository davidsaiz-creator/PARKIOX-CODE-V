import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { TextFormat, getSortState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overrideSortStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC } from 'app/shared/util/pagination.constants';

import { getEntities } from './cuenta-vehiculo.reducer';

export const CuentaVehiculo = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [sortState, setSortState] = useState(overrideSortStateWithQueryParams(getSortState(pageLocation, 'id'), pageLocation.search));

  const cuentaVehiculoList = useAppSelector(state => state.cuentaVehiculo.entities);
  const loading = useAppSelector(state => state.cuentaVehiculo.loading);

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
      <h2 id="cuenta-vehiculo-heading" data-cy="CuentaVehiculoHeading">
        Cuenta Vehiculos
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/cuenta-vehiculo/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Cuenta Vehiculo
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {cuentaVehiculoList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('color')}>
                  Color <FontAwesomeIcon icon={getSortIconByFieldName('color')} />
                </th>
                <th className="hand" onClick={sort('urlTarjetaPropiedad')}>
                  Url Tarjeta Propiedad <FontAwesomeIcon icon={getSortIconByFieldName('urlTarjetaPropiedad')} />
                </th>
                <th className="hand" onClick={sort('urlFoto')}>
                  Url Foto <FontAwesomeIcon icon={getSortIconByFieldName('urlFoto')} />
                </th>
                <th className="hand" onClick={sort('fechaRegistro')}>
                  Fecha Registro <FontAwesomeIcon icon={getSortIconByFieldName('fechaRegistro')} />
                </th>
                <th>
                  Cuenta <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Vehiculo <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {cuentaVehiculoList.map(cuentaVehiculo => (
                <tr key={`entity-${cuentaVehiculo.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/cuenta-vehiculo/${cuentaVehiculo.id}`} variant="link" size="sm">
                      {cuentaVehiculo.id}
                    </Button>
                  </td>
                  <td>{cuentaVehiculo.color}</td>
                  <td>{cuentaVehiculo.urlTarjetaPropiedad}</td>
                  <td>{cuentaVehiculo.urlFoto}</td>
                  <td>
                    {cuentaVehiculo.fechaRegistro ? (
                      <TextFormat type="date" value={cuentaVehiculo.fechaRegistro} format={APP_DATE_FORMAT} />
                    ) : null}
                  </td>
                  <td>
                    {cuentaVehiculo.cuenta ? (
                      <Link to={`/cuenta/${cuentaVehiculo.cuenta.id}`}>{cuentaVehiculo.cuenta.numeroDocumento}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td>
                    {cuentaVehiculo.vehiculo ? (
                      <Link to={`/vehiculo/${cuentaVehiculo.vehiculo.id}`}>{cuentaVehiculo.vehiculo.placa}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button
                        as={Link as any}
                        to={`/cuenta-vehiculo/${cuentaVehiculo.id}`}
                        variant="info"
                        size="sm"
                        data-cy="entityDetailsButton"
                      >
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/cuenta-vehiculo/${cuentaVehiculo.id}/edit`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() => (globalThis.location.href = `/cuenta-vehiculo/${cuentaVehiculo.id}/delete`)}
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
          !loading && <div className="alert alert-warning">Ningún Cuenta Vehiculos encontrado</div>
        )}
      </div>
    </div>
  );
};

export default CuentaVehiculo;
