const { Given, When, Then } = require('@cucumber/cucumber');
const request = require('sync-request');
const assert = require('assert');

let pedidoParaFabricar = {};

Given('el Pedido con {int} {string} {string} {string} {int}', function(cuit, fechaPedido, fechaEntrega, producto, cantidad) {
    this.cliente = request('GET', `http://mrp-backend:8080/clientes/${cuit}`);
    this.clienteData = JSON.parse(this.cliente.getBody('utf8')).data;


    this.producto = request('GET', `http://mrp-backend:8080/productos/${encodeURIComponent(producto)}`);
    this.productoData = JSON.parse(this.producto.getBody('utf8')).data;
    

    pedidoParaFabricar = {
        fecha_pedido: fechaPedido,
        fecha_entrega: fechaEntrega,
        cantidad: cantidad,
        cliente: this.clienteData,
        ordenesDeTrabajo: [],
        producto: this.productoData,
        estado: "PENDIENTE"
    };

    // console.log(pedidoParaFabricar.producto);
});

Given('el taller para fabricar {string}', function(taller) {
    this.taller = taller;
});

Given('tomando como base de planificación la fecha Pedido {string}', function(fechaPedido) {
        this.fechaFabricar = fechaPedido.replace(/\//g, '-') + 'T00:00:00';

});

When('se solicita planificar con esquema de Pronta Entregar', function() {

    this.planificacion = request('POST',
        `http://mrp-backend:8080/planificaciones?tallerCodigo=${encodeURIComponent(this.taller)}&esEntregaTardia=false`, {
            json: pedidoParaFabricar
    });


    const json = JSON.parse(this.planificacion.getBody('utf8'));    
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    };

    console.log(this.response.message);


    console.log("Planificaciones tempranas:");
    console.log(this.nombreProducto + ":");
    this.response.data.forEach((p, i) => {
        console.log(`Tarea ${i + 1}: ${p.tarea?.nombre}, equipo = ${p.equipo?.codigo}, inicio = ${p.inicio}, fin = ${p.fin}`);
    });
});

Then('se obtiene el status {int} y la rta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});



Given('el pedido con {int} {string} {string} {string} {int}', function(cuit, fechaPedido, fechaEntrega, producto, cantidad) {
    this.cliente = request('GET', `http://mrp-backend:8080/clientes/${cuit}`);
    this.clienteData = JSON.parse(this.cliente.getBody('utf8')).data;


    this.producto = request('GET', `http://mrp-backend:8080/productos/${encodeURIComponent(producto)}`);
    this.productoData = JSON.parse(this.producto.getBody('utf8')).data;
    

    pedidoParaFabricar = {
        fecha_pedido: fechaPedido,
        fecha_entrega: fechaEntrega,
        cantidad: cantidad,
        cliente: this.clienteData,
        ordenesDeTrabajo: [],
        producto: this.productoData,
        estado: "PENDIENTE"
    };

    // console.log(pedidoParaFabricar.producto);

});

Given('el Taller para fabricar: {string}', function(taller) {
    this.taller = taller;
});

Given('tomando como base de planificación la sig fecha {string}', function(fechaEntrega) {
    this.fechaFabricar = fechaEntrega.replace(/\//g, '-') + 'T00:00:00';

});

When('se solicita planificar con Entrega Tardía EDF', function() {

    this.planificacion = request('POST',
        `http://mrp-backend:8080/planificaciones?tallerCodigo=${encodeURIComponent(this.taller)}&esEntregaTardia=true`, {
            json: pedidoParaFabricar
    });

    const json = JSON.parse(this.planificacion.getBody('utf8'));    
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    };
    console.log(this.response.message);

    
    console.log("Planificaciones tardias:");
    console.log(this.nombreProducto + ":");
    this.response.data
    .reverse()
    .forEach((p, i) => {
        console.log(`Tarea ${i + 1}: ${p.tarea?.nombre}, equipo = ${p.equipo?.codigo}, inicio = ${p.inicio}, fin = ${p.fin}`);
    });
});

Then('se obtiene el Status: {int} y la Respuesta: {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});