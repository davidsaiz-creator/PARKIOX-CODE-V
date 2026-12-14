import dayjs from 'dayjs';

import { ICuenta } from 'app/shared/model/cuenta.model';
import { EstadoReserva } from 'app/shared/model/enumerations/estado-reserva.model';
import { IEspacio } from 'app/shared/model/espacio.model';
import { IVehiculo } from 'app/shared/model/vehiculo.model';

export interface IReserva {
  id?: number;
  codigoReserva?: string;
  fechaReserva?: dayjs.Dayjs;
  fechaInicio?: dayjs.Dayjs;
  fechaFin?: dayjs.Dayjs;
  valorTotal?: number;
  estado?: keyof typeof EstadoReserva;
  observaciones?: string | null;
  fechaCancelacion?: dayjs.Dayjs | null;
  cuenta?: ICuenta;
  vehiculo?: IVehiculo;
  espacio?: IEspacio;
}

export const defaultValue: Readonly<IReserva> = {};
