import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import FotoSitio from './foto-sitio';
import FotoSitioDeleteDialog from './foto-sitio-delete-dialog';
import FotoSitioDetail from './foto-sitio-detail';
import FotoSitioUpdate from './foto-sitio-update';

const FotoSitioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<FotoSitio />} />
    <Route path="new" element={<FotoSitioUpdate />} />
    <Route path=":id">
      <Route index element={<FotoSitioDetail />} />
      <Route path="edit" element={<FotoSitioUpdate />} />
      <Route path="delete" element={<FotoSitioDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default FotoSitioRoutes;
