import { TipoVehiculo } from 'app/shared/model/enumerations/tipo-vehiculo.model';
import { ISitio } from 'app/shared/model/sitio.model';

export interface IEspacio {
  id?: number;
  numero?: string;
  largo?: number | null;
  ancho?: number | null;
  alturaMaxima?: number | null;
  tipoVehiculo?: keyof typeof TipoVehiculo;
  sitio?: ISitio;
}

export const defaultValue: Readonly<IEspacio> = {};
