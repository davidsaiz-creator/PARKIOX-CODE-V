import dayjs from 'dayjs';

import { IReserva } from 'app/shared/model/reserva.model';
import { ISitio } from 'app/shared/model/sitio.model';

export interface IResena {
  id?: number;
  calificacion?: number;
  comentario?: string;
  creadoEn?: dayjs.Dayjs;
  reserva?: IReserva;
  sitio?: ISitio;
}

export const defaultValue: Readonly<IResena> = {};
