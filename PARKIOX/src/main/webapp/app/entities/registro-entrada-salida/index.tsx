import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import RegistroEntradaSalida from './registro-entrada-salida';
import RegistroEntradaSalidaDeleteDialog from './registro-entrada-salida-delete-dialog';
import RegistroEntradaSalidaDetail from './registro-entrada-salida-detail';
import RegistroEntradaSalidaUpdate from './registro-entrada-salida-update';

const RegistroEntradaSalidaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<RegistroEntradaSalida />} />
    <Route path="new" element={<RegistroEntradaSalidaUpdate />} />
    <Route path=":id">
      <Route index element={<RegistroEntradaSalidaDetail />} />
      <Route path="edit" element={<RegistroEntradaSalidaUpdate />} />
      <Route path="delete" element={<RegistroEntradaSalidaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default RegistroEntradaSalidaRoutes;
