import { Injectable } from '@angular/core';
import { Cliente } from './cliente';
import { Observable } from 'rxjs';
import { DataPackage } from '../data-package';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ClientesService {

    private clientesUrl = 'rest/clientes';

    constructor(
        private http: HttpClient
    ) { }

    all(): Observable<DataPackage> {
        return this.http.get<DataPackage>(this.clientesUrl);
    }

    get(cuit: number): Observable<DataPackage> {
        return this.http.get<DataPackage>(`${this.clientesUrl}/${cuit}`);
    }

    save(aCliente: Cliente): Observable<DataPackage> {
        return aCliente.id
            ? this.http.put<DataPackage>(this.clientesUrl, aCliente)
            : this.http.post<DataPackage>(this.clientesUrl, aCliente);
    }

    remove(cuit: number): Observable<DataPackage> {
        return this.http.delete<DataPackage>(`${this.clientesUrl}/${cuit}`);
    }
}
