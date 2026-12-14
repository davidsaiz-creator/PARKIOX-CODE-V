import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';

export interface IVehiculo {
  id?: number;
  placa?: string;
  marca?: string;
  modelo?: string;
  tipoVehiculo?: keyof typeof TipoVehiculo;
}

export const defaultValue: Readonly<IVehiculo> = {};
