import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';
import { ISitio } from 'app/shared/model/sitio.model';

export interface ITarifa {
  id?: number;
  nombreTarifa?: string;
  descripcion?: string | null;
  valor?: number;
  estado?: string;
  tipoVehiculo?: keyof typeof TipoVehiculo;
  sitio?: ISitio;
}

export const defaultValue: Readonly<ITarifa> = {};
