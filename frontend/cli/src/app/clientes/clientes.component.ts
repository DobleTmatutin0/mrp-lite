import { Component } from '@angular/core';
import { Cliente } from './cliente';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ClientesService } from './clientes.service';

@Component({
  selector: 'app-clientes',
  imports: [CommonModule, RouterModule],
  templateUrl: 'clientes.component.html',
  styles: ``
})
export class ClientesComponent {
    clientes: Cliente[] = [];

    constructor (
        private cliente_Service: ClientesService
    ) {}

    getClientes(): void {
        this.cliente_Service.all()
            .subscribe(dataPackage => this.clientes = <Cliente[]>dataPackage.data);
    }

    remove(cuit: number): void {
        this.cliente_Service.remove(cuit)
            .subscribe(dataPackage => this.getClientes());
    }

    ngOnInit() {
        this.getClientes();
    }
}
