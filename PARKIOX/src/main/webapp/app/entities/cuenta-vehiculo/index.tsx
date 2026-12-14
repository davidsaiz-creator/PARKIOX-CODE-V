import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CuentaVehiculo from './cuenta-vehiculo';
import CuentaVehiculoDeleteDialog from './cuenta-vehiculo-delete-dialog';
import CuentaVehiculoDetail from './cuenta-vehiculo-detail';
import CuentaVehiculoUpdate from './cuenta-vehiculo-update';

const CuentaVehiculoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CuentaVehiculo />} />
    <Route path="new" element={<CuentaVehiculoUpdate />} />
    <Route path=":id">
      <Route index element={<CuentaVehiculoDetail />} />
      <Route path="edit" element={<CuentaVehiculoUpdate />} />
      <Route path="delete" element={<CuentaVehiculoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CuentaVehiculoRoutes;
