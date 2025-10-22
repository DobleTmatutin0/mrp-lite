import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { DataPackage } from '../data-package';
import { Producto } from './producto';

@Injectable({
  providedIn: 'root'
})

export class ProductoTareasService {

    private producto_TareaUrl = 'rest/productos';

    constructor(
        private http: HttpClient
    ) { }

    all(): Observable<DataPackage> {
        return this.http.get<DataPackage>(this.producto_TareaUrl);
    }

    get(nombre: string): Observable<DataPackage> {
        return this.http.get<DataPackage>(`${this.producto_TareaUrl}/${nombre}`);
    }

    save(aProducto: Producto): Observable<DataPackage> {
        return aProducto.id
            ? this.http.put<DataPackage>(this.producto_TareaUrl, aProducto)
            : this.http.post<DataPackage>(this.producto_TareaUrl, aProducto);
    }

    remove(nombre: string): Observable<DataPackage> {
        return this.http.delete<DataPackage>(`${this.producto_TareaUrl}/${nombre}`);
    }
    
}
