import { Routes } from '@angular/router';
import {HomeComponent } from './home/home.component';
import { ClientesComponent } from './clientes/clientes.component';
import { TiposDeEquipoComponent } from './tipos-de-equipo/tipos-de-equipo.component';
import { ClientesDetailComponent } from './clientes/clientes-detail/clientes-detail.component';
import { TipoEquipoDetailComponent } from './tipos-de-equipo/tipo-equipo-detail/tipo-equipo-detail.component';
import { TallerEquiposComponent } from './taller-equipos/taller-equipos.component';
import { TallerEquipoDetailComponent } from './taller-equipos/taller-equipo-detail/taller-equipo-detail.component';
import { ProductoTareasComponent } from './producto-tareas/producto-tareas.component';
import { ProductoTareasDetailComponent } from './producto-tareas/producto-tareas-detail/producto-tareas-detail.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'clientes', component: ClientesComponent },
    { path: 'clientes/:cuit', component: ClientesDetailComponent },
    { path: 'tiposequipo', component: TiposDeEquipoComponent },
    { path: 'tiposequipo/:nombre', component: TipoEquipoDetailComponent },
    { path: 'talleres', component: TallerEquiposComponent },
    { path: 'talleres/:codigo', component: TallerEquipoDetailComponent },
    { path: 'productos', component: ProductoTareasComponent },
    { path: 'productos/:nombre', component: ProductoTareasDetailComponent },
    
];
