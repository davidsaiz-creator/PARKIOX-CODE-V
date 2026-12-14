import dayjs from 'dayjs';

import { Rol } from 'app/shared/model/enumerations/rol.model';

export interface IUsuario {
  id?: number;
  email?: string;
  password?: string;
  rol?: keyof typeof Rol;
  fechaCreacion?: dayjs.Dayjs;
}

export const defaultValue: Readonly<IUsuario> = {};
