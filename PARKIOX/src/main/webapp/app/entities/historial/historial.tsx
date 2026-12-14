import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, TextFormat, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './historial.reducer';

export const Historial = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const historialList = useAppSelector(state => state.historial.entities);
  const loading = useAppSelector(state => state.historial.loading);
  const totalItems = useAppSelector(state => state.historial.totalItems);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        page: paginationState.activePage - 1,
        size: paginationState.itemsPerPage,
        sort: `${paginationState.sort},${paginationState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [paginationState.activePage, paginationState.order, paginationState.sort]);

  useEffect(() => {
    const params = new URLSearchParams(pageLocation.search);
    const page = params.get('page');
    const sort = params.get(SORT);
    if (page && sort) {
      const sortSplit = sort.split(',');
      setPaginationState({
        ...paginationState,
        activePage: +page,
        sort: sortSplit[0],
        order: sortSplit[1],
      });
    }
  }, [pageLocation.search]);

  const sort = p => () => {
    setPaginationState({
      ...paginationState,
      order: paginationState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handlePagination = currentPage =>
    setPaginationState({
      ...paginationState,
      activePage: currentPage,
    });

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = paginationState.sort;
    const { order } = paginationState;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="historial-heading" data-cy="HistorialHeading">
        Historials
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/historial/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Historial
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {historialList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('creadoEn')}>
                  Creado En <FontAwesomeIcon icon={getSortIconByFieldName('creadoEn')} />
                </th>
                <th className="hand" onClick={sort('entradaReal')}>
                  Entrada Real <FontAwesomeIcon icon={getSortIconByFieldName('entradaReal')} />
                </th>
                <th className="hand" onClick={sort('salidaReal')}>
                  Salida Real <FontAwesomeIcon icon={getSortIconByFieldName('salidaReal')} />
                </th>
                <th className="hand" onClick={sort('metodoAcceso')}>
                  Metodo Acceso <FontAwesomeIcon icon={getSortIconByFieldName('metodoAcceso')} />
                </th>
                <th className="hand" onClick={sort('observaciones')}>
                  Observaciones <FontAwesomeIcon icon={getSortIconByFieldName('observaciones')} />
                </th>
                <th>
                  Registro Entrada Salida <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Reserva <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Usuario <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {historialList.map(historial => (
                <tr key={`entity-${historial.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/historial/${historial.id}`} variant="link" size="sm">
                      {historial.id}
                    </Button>
                  </td>
                  <td>{historial.creadoEn ? <TextFormat type="date" value={historial.creadoEn} format={APP_DATE_FORMAT} /> : null}</td>
                  <td>
                    {historial.entradaReal ? <TextFormat type="date" value={historial.entradaReal} format={APP_DATE_FORMAT} /> : null}
                  </td>
                  <td>{historial.salidaReal ? <TextFormat type="date" value={historial.salidaReal} format={APP_DATE_FORMAT} /> : null}</td>
                  <td>{historial.metodoAcceso}</td>
                  <td>{historial.observaciones}</td>
                  <td>
                    {historial.registroEntradaSalida ? (
                      <Link to={`/registro-entrada-salida/${historial.registroEntradaSalida.id}`}>
                        {historial.registroEntradaSalida.id}
                      </Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td>{historial.reserva ? <Link to={`/reserva/${historial.reserva.id}`}>{historial.reserva.codigoReserva}</Link> : ''}</td>
                  <td>{historial.usuario ? <Link to={`/usuario/${historial.usuario.id}`}>{historial.usuario.email}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/historial/${historial.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/historial/${historial.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() =>
                          (globalThis.location.href = `/historial/${historial.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
                        }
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
          !loading && <div className="alert alert-warning">Ningún Historials encontrado</div>
        )}
      </div>
      {totalItems ? (
        <div className={historialList && historialList.length > 0 ? '' : 'd-none'}>
          <div className="justify-content-center d-flex">
            <JhiItemCount page={paginationState.activePage} total={totalItems} itemsPerPage={paginationState.itemsPerPage} />
          </div>
          <div className="justify-content-center d-flex">
            <JhiPagination
              activePage={paginationState.activePage}
              onSelect={handlePagination}
              maxButtons={5}
              itemsPerPage={paginationState.itemsPerPage}
              totalItems={totalItems}
            />
          </div>
        </div>
      ) : (
        ''
      )}
    </div>
  );
};

export default Historial;
