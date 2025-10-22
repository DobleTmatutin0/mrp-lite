import { CommonModule, Location, UpperCasePipe } from '@angular/common';
import { Component } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { TipoEquipo } from '../tipoEquipo';
import { TipoEquipoService } from '../tipo-equipo.service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-tipo-equipo-detail',
  imports: [CommonModule, FormsModule, UpperCasePipe],
  templateUrl: 'tipo-equipo-detail.component.html',
  styles: ``
})
export class TipoEquipoDetailComponent {
    tipoEquipo!: TipoEquipo;
    searching: boolean = false;
    searchingFailede: boolean = false;

    constructor(
        private route: ActivatedRoute,
        private location: Location,
        private tipoEquipo_Service: TipoEquipoService,
    ) {}

    get(): void {
        const nombre = this.route.snapshot.paramMap.get('nombre')!;
        if (nombre === 'new') {
            this.tipoEquipo = <TipoEquipo> {};
        }
        else {
            this.tipoEquipo_Service.get(nombre)
                .subscribe(dataPackage => this.tipoEquipo = <TipoEquipo>dataPackage.data);
        }
    }

    goBack(): void {
        this.location.back();
    }

    save(): void {
        this.tipoEquipo_Service.save(this.tipoEquipo)
            .subscribe(dataPackage => {
                this.tipoEquipo = <TipoEquipo>dataPackage.data;
            });
    }

    ngOnInit() {
        this.get();
    }

}
