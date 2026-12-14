import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { getSortState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overrideSortStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC } from 'app/shared/util/pagination.constants';

import { getEntities } from './horario-tarifa.reducer';

export const HorarioTarifa = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [sortState, setSortState] = useState(overrideSortStateWithQueryParams(getSortState(pageLocation, 'id'), pageLocation.search));

  const horarioTarifaList = useAppSelector(state => state.horarioTarifa.entities);
  const loading = useAppSelector(state => state.horarioTarifa.loading);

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
      <h2 id="horario-tarifa-heading" data-cy="HorarioTarifaHeading">
        Horario Tarifas
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/horario-tarifa/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Horario Tarifa
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {horarioTarifaList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('diaSemana')}>
                  Dia Semana <FontAwesomeIcon icon={getSortIconByFieldName('diaSemana')} />
                </th>
                <th className="hand" onClick={sort('horaInicio')}>
                  Hora Inicio <FontAwesomeIcon icon={getSortIconByFieldName('horaInicio')} />
                </th>
                <th className="hand" onClick={sort('horaFin')}>
                  Hora Fin <FontAwesomeIcon icon={getSortIconByFieldName('horaFin')} />
                </th>
                <th>
                  Tarifa <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {horarioTarifaList.map(horarioTarifa => (
                <tr key={`entity-${horarioTarifa.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/horario-tarifa/${horarioTarifa.id}`} variant="link" size="sm">
                      {horarioTarifa.id}
                    </Button>
                  </td>
                  <td>{horarioTarifa.diaSemana}</td>
                  <td>{horarioTarifa.horaInicio}</td>
                  <td>{horarioTarifa.horaFin}</td>
                  <td>
                    {horarioTarifa.tarifa ? <Link to={`/tarifa/${horarioTarifa.tarifa.id}`}>{horarioTarifa.tarifa.nombreTarifa}</Link> : ''}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button
                        as={Link as any}
                        to={`/horario-tarifa/${horarioTarifa.id}`}
                        variant="info"
                        size="sm"
                        data-cy="entityDetailsButton"
                      >
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/horario-tarifa/${horarioTarifa.id}/edit`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() => (globalThis.location.href = `/horario-tarifa/${horarioTarifa.id}/delete`)}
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
          !loading && <div className="alert alert-warning">Ningún Horario Tarifas encontrado</div>
        )}
      </div>
    </div>
  );
};

export default HorarioTarifa;
