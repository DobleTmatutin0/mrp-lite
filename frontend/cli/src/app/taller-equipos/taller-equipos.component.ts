import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { Taller } from './taller';
import { TallerEquiposService } from './taller-equipos.service';

@Component({
  selector: 'app-taller-equipos',
  imports: [CommonModule, RouterModule],
  templateUrl: 'taller-equipos.component.html',
  styles: ``
})

export class TallerEquiposComponent {
    talleres: Taller[] = [];

    constructor(
        private tye_Service: TallerEquiposService
    ) {}

    getTalleres(): void {
        this.tye_Service.all()
            .subscribe(dataPackage => this.talleres = <Taller[]>dataPackage.data);
    }

    remove(nombre: string): void {
        this.tye_Service.remove(nombre)
            .subscribe(dataPackage => this.getTalleres());
    }

    ngOnInit() {
        this.getTalleres();
    }
}
