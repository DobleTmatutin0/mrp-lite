import { TipoEquipo } from "../tipos-de-equipo/tipoEquipo";

export interface Equipo {
    id: number;
    codigo: string;
    capacidad: number;
    tipoEquipo: TipoEquipo;
}