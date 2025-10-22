import { Injectable } from '@angular/core';
import { TipoEquipoService } from '../tipos-de-equipo/tipo-equipo.service';
import { catchError, debounceTime, distinctUntilChanged, map, Observable, of, switchMap, tap } from 'rxjs';
import { TipoEquipo } from '../tipos-de-equipo/tipoEquipo';

@Injectable({
  providedIn: 'root'
})

export class TipoEquipoTypeaheadService {

    searching: boolean = false;
    searchFailed: boolean = false;

    constructor(private tipoEquipo_Service: TipoEquipoService) {}

    searchTipoEquipo = (text$: Observable<string>): Observable<any[]> =>
        text$.pipe(
            debounceTime(300),
            distinctUntilChanged(),
            tap(() => (this.searching = true)),
            switchMap((term) =>
                this.tipoEquipo_Service.search(term).pipe(
                    map(resp => {
                        let tiposEquipo = <TipoEquipo[]>resp.data;
                        return tiposEquipo;
                    }),
                )
                .pipe(
                    tap(() => this.searchFailed = false),
                    catchError(() => {
                        this.searchFailed = true;
                        return of([]);
                    })  
                )    
            ),
        tap(() => (this.searching = false))
      );
  
    resultFormat(value: any) {
        return value.nombre;
    }
  
    inputFormat(value: any) {
        return value ? value.nombre : null;
    }
  
    /*
        otra forma de escribir las funciones de arriba:
        resultFormat = (tipo: TipoEquipo) => tipo.nombre;
        inputFormat = (tipo: TipoEquipo) => tipo.nombre;
    */
}
