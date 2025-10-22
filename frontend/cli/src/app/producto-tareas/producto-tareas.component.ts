import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { Producto } from './producto';
import { ProductoTareasService } from './producto-tareas.service';
// import { UrlUtilsService } from '../url-utils/url-utils.service';

@Component({
  selector: 'app-producto-tareas',
  imports: [CommonModule, RouterModule],
  templateUrl: 'producto-tareas.component.html',
  styles: ``
})

export class ProductoTareasComponent {
    productos: Producto[] = [];

    constructor(
        private producto_Tarea_Service: ProductoTareasService,
        // public url_utils: UrlUtilsService,
    ) {}

    gerProductos(): void {
        this.producto_Tarea_Service.all()
            .subscribe(dataPackage => this.productos = <Producto[]> dataPackage.data);
    }

    remove(nombre: string): void {
        this.producto_Tarea_Service.remove(nombre)
            .subscribe(dataPackage => this.gerProductos());
    }

    ngOnInit() {
        this.gerProductos();
    }

}
