import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { DataPackage } from '../data-package';
import { HttpClient } from '@angular/common/http';
import { TipoEquipo } from './tipoEquipo';

@Injectable({
  providedIn: 'root'
})
export class TipoEquipoService {
    
    private tipoEquipoUrl = 'rest/tiposequipo';

    constructor(
        private http: HttpClient
    ) {}

    all(): Observable<DataPackage> {
      return this.http.get<DataPackage>(this.tipoEquipoUrl);
    }

    get(nombre: string): Observable<DataPackage> {
        return this.http.get<DataPackage>(`${this.tipoEquipoUrl}/${nombre}`);
    }

    save(aTipoEquipo: TipoEquipo): Observable<DataPackage> {
        return aTipoEquipo.id
            ? this.http.put<DataPackage>(this.tipoEquipoUrl, aTipoEquipo)
            : this.http.post<DataPackage>(this.tipoEquipoUrl, aTipoEquipo);
    }

    remove(nombre: string): Observable<DataPackage> {
        return this.http.delete<DataPackage>(`${this.tipoEquipoUrl}/${nombre}`);
    }

    search(searchTerm: string): Observable<DataPackage> {
        return this.http.get<DataPackage>(`${this.tipoEquipoUrl}/search/${searchTerm}`);
    }
    
}
