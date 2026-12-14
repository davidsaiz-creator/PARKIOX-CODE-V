import { TipoDocumento } from 'app/shared/model/enumerations/tipo-documento.model';
import { IUsuario } from 'app/shared/model/usuario.model';

export interface ICuenta {
  id?: number;
  tipoDocumento?: keyof typeof TipoDocumento;
  numeroDocumento?: string;
  primerNombre?: string;
  segundoNombre?: string | null;
  primerApellido?: string;
  segundoApellido?: string | null;
  telefono?: string;
  imagenPerfil?: string | null;
  usuario?: IUsuario;
}

export const defaultValue: Readonly<ICuenta> = {};
