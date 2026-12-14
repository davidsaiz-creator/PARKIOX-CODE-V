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

import { getEntities } from './registro-entrada-salida.reducer';

export const RegistroEntradaSalida = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const registroEntradaSalidaList = useAppSelector(state => state.registroEntradaSalida.entities);
  const loading = useAppSelector(state => state.registroEntradaSalida.loading);
  const totalItems = useAppSelector(state => state.registroEntradaSalida.totalItems);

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
      <h2 id="registro-entrada-salida-heading" data-cy="RegistroEntradaSalidaHeading">
        Registro Entrada Salidas
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link
            to="/registro-entrada-salida/new"
            className="btn btn-primary jh-create-entity"
            id="jh-create-entity"
            data-cy="entityCreateButton"
          >
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Registro Entrada Salida
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {registroEntradaSalidaList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('fechaHoraEntrada')}>
                  Fecha Hora Entrada <FontAwesomeIcon icon={getSortIconByFieldName('fechaHoraEntrada')} />
                </th>
                <th className="hand" onClick={sort('fechaHoraSalida')}>
                  Fecha Hora Salida <FontAwesomeIcon icon={getSortIconByFieldName('fechaHoraSalida')} />
                </th>
                <th className="hand" onClick={sort('montoCobrado')}>
                  Monto Cobrado <FontAwesomeIcon icon={getSortIconByFieldName('montoCobrado')} />
                </th>
                <th>
                  Espacio <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Tarifa <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Vehiculo <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {registroEntradaSalidaList.map(registroEntradaSalida => (
                <tr key={`entity-${registroEntradaSalida.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/registro-entrada-salida/${registroEntradaSalida.id}`} variant="link" size="sm">
                      {registroEntradaSalida.id}
                    </Button>
                  </td>
                  <td>
                    {registroEntradaSalida.fechaHoraEntrada ? (
                      <TextFormat type="date" value={registroEntradaSalida.fechaHoraEntrada} format={APP_DATE_FORMAT} />
                    ) : null}
                  </td>
                  <td>
                    {registroEntradaSalida.fechaHoraSalida ? (
                      <TextFormat type="date" value={registroEntradaSalida.fechaHoraSalida} format={APP_DATE_FORMAT} />
                    ) : null}
                  </td>
                  <td>{registroEntradaSalida.montoCobrado}</td>
                  <td>
                    {registroEntradaSalida.espacio ? (
                      <Link to={`/espacio/${registroEntradaSalida.espacio.id}`}>{registroEntradaSalida.espacio.numero}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td>
                    {registroEntradaSalida.tarifa ? (
                      <Link to={`/tarifa/${registroEntradaSalida.tarifa.id}`}>{registroEntradaSalida.tarifa.nombreTarifa}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td>
                    {registroEntradaSalida.vehiculo ? (
                      <Link to={`/vehiculo/${registroEntradaSalida.vehiculo.id}`}>{registroEntradaSalida.vehiculo.placa}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button
                        as={Link as any}
                        to={`/registro-entrada-salida/${registroEntradaSalida.id}`}
                        variant="info"
                        size="sm"
                        data-cy="entityDetailsButton"
                      >
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/registro-entrada-salida/${registroEntradaSalida.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() =>
                          (globalThis.location.href = `/registro-entrada-salida/${registroEntradaSalida.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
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
          !loading && <div className="alert alert-warning">Ningún Registro Entrada Salidas encontrado</div>
        )}
      </div>
      {totalItems ? (
        <div className={registroEntradaSalidaList && registroEntradaSalidaList.length > 0 ? '' : 'd-none'}>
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

export default RegistroEntradaSalida;
