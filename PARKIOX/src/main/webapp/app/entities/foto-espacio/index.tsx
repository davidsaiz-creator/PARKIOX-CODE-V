import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import FotoEspacio from './foto-espacio';
import FotoEspacioDeleteDialog from './foto-espacio-delete-dialog';
import FotoEspacioDetail from './foto-espacio-detail';
import FotoEspacioUpdate from './foto-espacio-update';

const FotoEspacioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<FotoEspacio />} />
    <Route path="new" element={<FotoEspacioUpdate />} />
    <Route path=":id">
      <Route index element={<FotoEspacioDetail />} />
      <Route path="edit" element={<FotoEspacioUpdate />} />
      <Route path="delete" element={<FotoEspacioDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default FotoEspacioRoutes;
