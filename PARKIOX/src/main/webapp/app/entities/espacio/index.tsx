import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Espacio from './espacio';
import EspacioDeleteDialog from './espacio-delete-dialog';
import EspacioDetail from './espacio-detail';
import EspacioUpdate from './espacio-update';

const EspacioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Espacio />} />
    <Route path="new" element={<EspacioUpdate />} />
    <Route path=":id">
      <Route index element={<EspacioDetail />} />
      <Route path="edit" element={<EspacioUpdate />} />
      <Route path="delete" element={<EspacioDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default EspacioRoutes;
