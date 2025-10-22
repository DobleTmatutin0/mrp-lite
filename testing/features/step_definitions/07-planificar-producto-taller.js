const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber'); 

const request = require('sync-request');

Given('el producto: {string}', function(producto) {
    this.nombreProducto = producto;
});

Given('el taller: {string}', function(taller) {
    this.codigoTaller = taller;
});

Given('tomando como base de planificación la fecha {string}', function(fecha) {
    // Convertir de "2023/01/01" a "2023-01-01T00:00:00"
    this.fechaISO = fecha.replace(/\//g, '-') + 'T00:00:00';

});

When('se solicita planificar con esquema de pronta entregar', function() {
    this.planificacion = request('POST',
        `http://mrp-backend:8080/planificaciones?productoNombre=${encodeURIComponent(this.nombreProducto)}&tallerCodigo=${encodeURIComponent(this.codigoTaller)}&fechaBase=${encodeURIComponent(this.fechaISO)}&esEntregaTardia=false`);


    const json = JSON.parse(this.planificacion.getBody('utf8'));    
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    };
    
    // Podés imprimir algunas cosas
    console.log("Planificaciones tempranas:");
    console.log(this.nombreProducto + ":");

    this.response.data.forEach((p, i) => {
        console.log(`Tarea ${i + 1}, equipo = ${p.equipo?.codigo}, inicio = ${p.inicio}, fin = ${p.fin}`);
    });
    
});


Then('se obtiene el {int} y la {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});


// SEGUNDO ESCENARIO


Given('el Producto: {string}', function(producto) {
    this.nombreProducto = producto;
});

Given('el Taller: {string}', function(taller) {
    this.codigoTaller = taller;
});

Given('tomando como base de planificación la Fecha de entrega {string}', function(fecha) {
    this.fechaISO = fecha.replace(/\//g, '-') + 'T00:00:00';
});

When('se solicita planificar con entrega tardía EDF', function() {
    this.planificacion = request('POST',
        `http://mrp-backend:8080/planificaciones?productoNombre=${encodeURIComponent(this.nombreProducto)}&tallerCodigo=${encodeURIComponent(this.codigoTaller)}&fechaBase=${encodeURIComponent(this.fechaISO)}&esEntregaTardia=true`);


    const json = JSON.parse(this.planificacion.getBody('utf8'));    
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    };
    
    // Podés imprimir algunas cosas
    console.log("Planificaciones tardias:");
    console.log(this.nombreProducto + ":");
    this.response.data
    .reverse()
    .forEach((p, i) => {
        console.log(
          `Tarea ${i + 1}, equipo = ${p.equipo?.codigo}, inicio = ${p.inicio}, fin = ${p.fin}`
        );
    });
        
});

Then('se Obtiene el {int} y la {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});
