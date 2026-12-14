import dayjs from 'dayjs';

import { ISitio } from 'app/shared/model/sitio.model';

export interface IFotoSitio {
  id?: number;
  urlFoto?: string;
  fechaSubida?: dayjs.Dayjs;
  sitio?: ISitio;
}

export const defaultValue: Readonly<IFotoSitio> = {};
