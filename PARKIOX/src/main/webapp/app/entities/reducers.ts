import cuenta from 'app/entities/cuenta/cuenta.reducer';
import cuentaVehiculo from 'app/entities/cuenta-vehiculo/cuenta-vehiculo.reducer';
import espacio from 'app/entities/espacio/espacio.reducer';
import favorito from 'app/entities/favorito/favorito.reducer';
import fotoEspacio from 'app/entities/foto-espacio/foto-espacio.reducer';
import fotoSitio from 'app/entities/foto-sitio/foto-sitio.reducer';
import historial from 'app/entities/historial/historial.reducer';
import horarioTarifa from 'app/entities/horario-tarifa/horario-tarifa.reducer';
import pago from 'app/entities/pago/pago.reducer';
import registroEntradaSalida from 'app/entities/registro-entrada-salida/registro-entrada-salida.reducer';
import resena from 'app/entities/resena/resena.reducer';
import reserva from 'app/entities/reserva/reserva.reducer';
import sitio from 'app/entities/sitio/sitio.reducer';
import tarifa from 'app/entities/tarifa/tarifa.reducer';
import usuario from 'app/entities/usuario/usuario.reducer';
import vehiculo from 'app/entities/vehiculo/vehiculo.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  usuario,
  cuenta,
  vehiculo,
  cuentaVehiculo,
  sitio,
  fotoSitio,
  espacio,
  fotoEspacio,
  tarifa,
  horarioTarifa,
  reserva,
  favorito,
  registroEntradaSalida,
  historial,
  resena,
  pago,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
