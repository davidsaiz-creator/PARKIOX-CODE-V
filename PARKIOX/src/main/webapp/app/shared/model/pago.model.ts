import dayjs from 'dayjs';

import { EstadoPago } from 'app/shared/model/enumerations/estado-pago.model';
import { MetodoPago } from 'app/shared/model/enumerations/metodo-pago.model';
import { IReserva } from 'app/shared/model/reserva.model';

export interface IPago {
  id?: number;
  monto?: number;
  metodoPago?: keyof typeof MetodoPago;
  estadoPago?: keyof typeof EstadoPago;
  referenciaExterna?: string;
  fechaDeCreacion?: dayjs.Dayjs;
  procesadoEn?: dayjs.Dayjs;
  comprobanteUrl?: string | null;
  reserva?: IReserva;
}

export const defaultValue: Readonly<IPago> = {};
