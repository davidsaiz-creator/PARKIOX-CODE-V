import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Tarifa from './tarifa';
import TarifaDeleteDialog from './tarifa-delete-dialog';
import TarifaDetail from './tarifa-detail';
import TarifaUpdate from './tarifa-update';

const TarifaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Tarifa />} />
    <Route path="new" element={<TarifaUpdate />} />
    <Route path=":id">
      <Route index element={<TarifaDetail />} />
      <Route path="edit" element={<TarifaUpdate />} />
      <Route path="delete" element={<TarifaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TarifaRoutes;
