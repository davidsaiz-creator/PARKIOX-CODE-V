import dayjs from 'dayjs';

import { ISitio } from 'app/shared/model/sitio.model';
import { IUsuario } from 'app/shared/model/usuario.model';

export interface IFavorito {
  id?: number;
  guardadoEn?: dayjs.Dayjs;
  sitio?: ISitio;
  usuario?: IUsuario;
}

export const defaultValue: Readonly<IFavorito> = {};
