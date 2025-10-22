import { CommonModule, UpperCasePipe } from '@angular/common';
import { Location } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Cliente } from '../cliente';
import { ActivatedRoute } from '@angular/router';
import { ClientesService } from '../clientes.service';
import { DataPackage } from '../../data-package';

@Component({
  selector: 'app-clientes-detail',
  imports: [CommonModule, FormsModule, UpperCasePipe],
  templateUrl: 'clientes-detail.component.html',
  styles: ``
})
export class ClientesDetailComponent {
    cliente!: Cliente;
    searching: boolean = false; // para q es esto?
    searchFailed: boolean = false; // para q es esto?

    constructor(
        private route: ActivatedRoute,
        private location: Location,
        private cliente_Service: ClientesService,
    ) {}

    get(): void {
        const cuit = this.route.snapshot.paramMap.get('cuit')!;
        if (cuit === 'new') {
            this.cliente = <Cliente> {};
        }
        else {
            this.cliente_Service.get(+cuit).subscribe(dataPackage => this.cliente = <Cliente>dataPackage.data);
        }
    }

    goBack(): void {
        this.location.back();
    }

    save(): void {
        this.cliente_Service.save(this.cliente).subscribe(dataPackage => {
            this.cliente = <Cliente>dataPackage.data;
        });
    }

    ngOnInit() {
        this.get();
    }
}
