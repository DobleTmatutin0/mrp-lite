import { CommonModule, Location, UpperCasePipe } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Producto } from '../producto';
import { ActivatedRoute } from '@angular/router';
import { ProductoTareasService } from '../producto-tareas.service';
import { TipoEquipo } from '../../tipos-de-equipo/tipoEquipo';
import { TipoEquipoTypeaheadService } from '../../typeAheads/tipo-equipo-typeahead.service';
import { NgbTypeaheadModule } from '@ng-bootstrap/ng-bootstrap';

@Component({
    selector: 'app-producto-tareas-detail',
    imports: [
        CommonModule,
        FormsModule,
        UpperCasePipe,
        NgbTypeaheadModule
    ],
    templateUrl: 'producto-tareas-detail.component.html',
    styles: ``
})

export class ProductoTareasDetailComponent {
    producto!: Producto;
    searching: boolean = false;
    searchingFailed: boolean = false;

    searchTipoEquipo: any;
    resultFormat: any;
    inputFormat: any;

    constructor(
        private route: ActivatedRoute,
        private location: Location,
        private pyt_Service: ProductoTareasService,
        public tipoEquipoTypeAhead: TipoEquipoTypeaheadService
    ) {
        this.searchTipoEquipo = this.tipoEquipoTypeAhead.searchTipoEquipo;
        this.resultFormat = this.tipoEquipoTypeAhead.resultFormat;
        this.inputFormat = this.tipoEquipoTypeAhead.inputFormat;
    }

    get(): void {
        const nombre = this.route.snapshot.paramMap.get('nombre')!;
        if (nombre === 'new') {
            this.producto = <Producto> {};
        }
        else {
            this.pyt_Service.get(nombre)
                .subscribe(dataPackage => this.producto = <Producto> dataPackage.data);
        }
    }

    goBack(): void {
        this.location.back();
    }

    save(): void {
        this.pyt_Service.save(this.producto)
            .subscribe(dataPackage => {
                this.producto = <Producto> dataPackage.data;
            }        
        );
    }

    addTarea() {
        this.producto.tareas.push({
            id: 0,
            nombre: "",
            orden: 0,
            tiempo: 0,
            tipoEquipo: <TipoEquipo>{}
        });
    }

    ngOnInit() {
        this.get();
    }
}
