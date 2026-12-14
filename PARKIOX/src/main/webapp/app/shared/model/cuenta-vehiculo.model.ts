import dayjs from 'dayjs';

import { ICuenta } from 'app/shared/model/cuenta.model';
import { IVehiculo } from 'app/shared/model/vehiculo.model';

export interface ICuentaVehiculo {
  id?: number;
  color?: string;
  urlTarjetaPropiedad?: string | null;
  urlFoto?: string;
  fechaRegistro?: dayjs.Dayjs;
  cuenta?: ICuenta;
  vehiculo?: IVehiculo;
}

export const defaultValue: Readonly<ICuentaVehiculo> = {};
