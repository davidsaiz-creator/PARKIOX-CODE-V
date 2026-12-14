import dayjs from 'dayjs';

import { IEspacio } from 'app/shared/model/espacio.model';

export interface IFotoEspacio {
  id?: number;
  urlFoto?: string;
  fechaSubida?: dayjs.Dayjs;
  espacio?: IEspacio;
}

export const defaultValue: Readonly<IFotoEspacio> = {};
