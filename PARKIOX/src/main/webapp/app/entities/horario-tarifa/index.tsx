import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import HorarioTarifa from './horario-tarifa';
import HorarioTarifaDeleteDialog from './horario-tarifa-delete-dialog';
import HorarioTarifaDetail from './horario-tarifa-detail';
import HorarioTarifaUpdate from './horario-tarifa-update';

const HorarioTarifaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<HorarioTarifa />} />
    <Route path="new" element={<HorarioTarifaUpdate />} />
    <Route path=":id">
      <Route index element={<HorarioTarifaDetail />} />
      <Route path="edit" element={<HorarioTarifaUpdate />} />
      <Route path="delete" element={<HorarioTarifaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default HorarioTarifaRoutes;
