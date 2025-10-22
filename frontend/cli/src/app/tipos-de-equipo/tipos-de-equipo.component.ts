import { Component } from '@angular/core';
import { TipoEquipo } from './tipoEquipo';
import { TipoEquipoService } from './tipo-equipo.service';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-tipos-de-equipo',
  imports: [CommonModule, RouterModule],
  templateUrl: 'tipos-de-equipo.component.html',
  styles: ``
})
export class TiposDeEquipoComponent {
    someTiposEquipo: TipoEquipo[] = [];

    constructor (
        private tipoEquipo_Service: TipoEquipoService
    ) {}

    getTiposEquipo(): void {
        this.tipoEquipo_Service.all()
            .subscribe(dataPackage => this.someTiposEquipo = <TipoEquipo[]>dataPackage.data);
    }

    remove(nombre: string): void {
        this.tipoEquipo_Service.remove(nombre)
            .subscribe(dataPackage => this.getTiposEquipo());
    }
    
    ngOnInit() {
        this.getTiposEquipo();
    }
}
