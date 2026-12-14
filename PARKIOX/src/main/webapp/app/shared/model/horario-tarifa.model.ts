import { DiaSemana } from 'app/shared/model/enumerations/dia-semana.model';
import { ITarifa } from 'app/shared/model/tarifa.model';

export interface IHorarioTarifa {
  id?: number;
  diaSemana?: keyof typeof DiaSemana;
  horaInicio?: string;
  horaFin?: string;
  tarifa?: ITarifa;
}

export const defaultValue: Readonly<IHorarioTarifa> = {};
