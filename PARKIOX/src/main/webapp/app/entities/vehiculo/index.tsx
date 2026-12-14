import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Vehiculo from './vehiculo';
import VehiculoDeleteDialog from './vehiculo-delete-dialog';
import VehiculoDetail from './vehiculo-detail';
import VehiculoUpdate from './vehiculo-update';

const VehiculoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Vehiculo />} />
    <Route path="new" element={<VehiculoUpdate />} />
    <Route path=":id">
      <Route index element={<VehiculoDetail />} />
      <Route path="edit" element={<VehiculoUpdate />} />
      <Route path="delete" element={<VehiculoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default VehiculoRoutes;
