import dayjs from 'dayjs';

import { IEspacio } from 'app/shared/model/espacio.model';
import { ITarifa } from 'app/shared/model/tarifa.model';
import { IVehiculo } from 'app/shared/model/vehiculo.model';

export interface IRegistroEntradaSalida {
  id?: number;
  fechaHoraEntrada?: dayjs.Dayjs;
  fechaHoraSalida?: dayjs.Dayjs;
  montoCobrado?: number;
  espacio?: IEspacio;
  tarifa?: ITarifa;
  vehiculo?: IVehiculo;
}

export const defaultValue: Readonly<IRegistroEntradaSalida> = {};
