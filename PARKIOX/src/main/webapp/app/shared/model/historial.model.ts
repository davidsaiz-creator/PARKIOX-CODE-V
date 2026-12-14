import dayjs from 'dayjs';

import { IRegistroEntradaSalida } from 'app/shared/model/registro-entrada-salida.model';
import { IReserva } from 'app/shared/model/reserva.model';
import { IUsuario } from 'app/shared/model/usuario.model';

export interface IHistorial {
  id?: number;
  creadoEn?: dayjs.Dayjs;
  entradaReal?: dayjs.Dayjs;
  salidaReal?: dayjs.Dayjs;
  metodoAcceso?: string | null;
  observaciones?: string | null;
  registroEntradaSalida?: IRegistroEntradaSalida;
  reserva?: IReserva;
  usuario?: IUsuario;
}

export const defaultValue: Readonly<IHistorial> = {};
