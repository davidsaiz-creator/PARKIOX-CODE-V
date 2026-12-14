import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import Cuenta from './cuenta';
import CuentaVehiculo from './cuenta-vehiculo';
import Espacio from './espacio';
import Favorito from './favorito';
import FotoEspacio from './foto-espacio';
import FotoSitio from './foto-sitio';
import Historial from './historial';
import HorarioTarifa from './horario-tarifa';
import Pago from './pago';
import RegistroEntradaSalida from './registro-entrada-salida';
import Resena from './resena';
import Reserva from './reserva';
import Sitio from './sitio';
import Tarifa from './tarifa';
import Usuario from './usuario';
import Vehiculo from './vehiculo';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/usuario/*" element={<Usuario />} />
        <Route path="/cuenta/*" element={<Cuenta />} />
        <Route path="/vehiculo/*" element={<Vehiculo />} />
        <Route path="/cuenta-vehiculo/*" element={<CuentaVehiculo />} />
        <Route path="/sitio/*" element={<Sitio />} />
        <Route path="/foto-sitio/*" element={<FotoSitio />} />
        <Route path="/espacio/*" element={<Espacio />} />
        <Route path="/foto-espacio/*" element={<FotoEspacio />} />
        <Route path="/tarifa/*" element={<Tarifa />} />
        <Route path="/horario-tarifa/*" element={<HorarioTarifa />} />
        <Route path="/reserva/*" element={<Reserva />} />
        <Route path="/favorito/*" element={<Favorito />} />
        <Route path="/registro-entrada-salida/*" element={<RegistroEntradaSalida />} />
        <Route path="/historial/*" element={<Historial />} />
        <Route path="/resena/*" element={<Resena />} />
        <Route path="/pago/*" element={<Pago />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
