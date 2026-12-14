export interface ISitio {
  id?: number;
  nombre?: string;
  direccion?: string;
  telefono?: string;
  horarioApertura?: string;
  horarioCierre?: string;
  descripcion?: string | null;
  urlCertificadoCtl?: string;
}

export const defaultValue: Readonly<ISitio> = {};
