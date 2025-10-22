import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { DataPackage } from '../data-package';
import { Taller } from './taller';

@Injectable({
  providedIn: 'root'
})

export class TallerEquiposService {

    private tyeUrl = 'rest/talleres';

    constructor(
        private http: HttpClient
    ) { }

    all(): Observable<DataPackage> {
        return this.http.get<DataPackage>(this.tyeUrl);
    }

    get(codigo: string): Observable<DataPackage> {
        return this.http.get<DataPackage>(`${this.tyeUrl}/${codigo}`);
    }

    save(aTaller: Taller): Observable<DataPackage> {
        return aTaller.id
            ? this.http.put<DataPackage>(this.tyeUrl, aTaller)
            : this.http.post<DataPackage>(this.tyeUrl, aTaller);
    }

    remove(codigo: string): Observable<DataPackage> {
        return this.http.delete<DataPackage>(`${this.tyeUrl}/${codigo}`);
    }
}
