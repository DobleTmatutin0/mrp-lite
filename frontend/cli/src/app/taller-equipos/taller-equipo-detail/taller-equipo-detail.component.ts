import { Component } from '@angular/core';
import { Taller } from '../taller';
import { ActivatedRoute } from '@angular/router';
import { CommonModule, Location, UpperCasePipe } from '@angular/common';
import { TallerEquiposService } from '../taller-equipos.service';
import { FormsModule } from '@angular/forms';
import { TipoEquipo } from '../../tipos-de-equipo/tipoEquipo';
import { Equipo } from '../equipo';
import { NgbTypeaheadModule } from '@ng-bootstrap/ng-bootstrap';
import { TipoEquipoService } from '../../tipos-de-equipo/tipo-equipo.service';
import { catchError, debounceTime, distinctUntilChanged, map, Observable, of, switchMap, tap } from 'rxjs';
import { TipoEquipoTypeaheadService } from '../../typeAheads/tipo-equipo-typeahead.service';

@Component({
    selector: 'app-taller-equipo-detail',
    imports: [
        CommonModule,
        FormsModule,
        UpperCasePipe,
        NgbTypeaheadModule
    ],
    templateUrl: 'taller-equipo-detail.component.html',
    styles: ``
})

export class TallerEquipoDetailComponent {
    taller!: Taller;

    searchTipoEquipo: any;
    resultFormat: any;
    inputFormat: any;

    constructor(
        private route: ActivatedRoute,
        private location: Location,
        private tye_Service: TallerEquiposService,
        private tipoEquipo_Service: TipoEquipoService,
        public tipoEquipoTypeAhead: TipoEquipoTypeaheadService
    ) {
        this.searchTipoEquipo = this.tipoEquipoTypeAhead.searchTipoEquipo;
        this.resultFormat = this.tipoEquipoTypeAhead.resultFormat;
        this.inputFormat = this.tipoEquipoTypeAhead.inputFormat;
    }


    get(): void {
        const codigo = this.route.snapshot.paramMap.get('codigo')!;
        if (codigo === 'new') {
            this.taller = <Taller> {
                equipos: <Equipo[]> []
            };
        }
        else {
            this.tye_Service.get(codigo)
                .subscribe(dataPackage => this.taller = <Taller>dataPackage.data);
        }
    }

    goBack(): void {
        this.location.back();
    }

    save(): void {
        this.tye_Service.save(this.taller)
            .subscribe(dataPackage => {
                this.taller = <Taller> dataPackage.data;
            }
        );
        console.log(this.taller.equipos);
    }

    addEquipo() {
        this.taller.equipos.push({
            id: 0,
            codigo:"",
            capacidad: 0,
            tipoEquipo:<TipoEquipo>{}
        });
    }

    ngOnInit() {
        this.get();
    }
}
