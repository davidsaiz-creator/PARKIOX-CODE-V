import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Favorito from './favorito';
import FavoritoDeleteDialog from './favorito-delete-dialog';
import FavoritoDetail from './favorito-detail';
import FavoritoUpdate from './favorito-update';

const FavoritoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Favorito />} />
    <Route path="new" element={<FavoritoUpdate />} />
    <Route path=":id">
      <Route index element={<FavoritoDetail />} />
      <Route path="edit" element={<FavoritoUpdate />} />
      <Route path="delete" element={<FavoritoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default FavoritoRoutes;
