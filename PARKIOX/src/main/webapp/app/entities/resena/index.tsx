import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Resena from './resena';
import ResenaDeleteDialog from './resena-delete-dialog';
import ResenaDetail from './resena-detail';
import ResenaUpdate from './resena-update';

const ResenaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Resena />} />
    <Route path="new" element={<ResenaUpdate />} />
    <Route path=":id">
      <Route index element={<ResenaDetail />} />
      <Route path="edit" element={<ResenaUpdate />} />
      <Route path="delete" element={<ResenaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ResenaRoutes;
