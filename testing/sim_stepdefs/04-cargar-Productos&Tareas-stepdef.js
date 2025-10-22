const assert = require('assert');
const { Given, When, Then } = require ('@cucumber/cucumber');

const request = require('sync-request');
const productosArray = {};

Given('que se ingresa el nuevo producto con {string}', function(nombreProducto) {
    this.nombreProducto = nombreProducto;
});

When('presiono el botón de guardar producto', async function() {
    // const newProducto = {
    //     nombre: this.nombreProducto,
    //     tareas: []
    // };

    this.response = await simCrearProducto(this.nombreProducto);
});

Then('se espera el siguientes status {int} con la sig respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});

async function simCrearProducto(nombre) {
    productosArray[nombre] = {
        nombre,
        tareas: []
    };

    return {
        status: 200,
        message: `Producto ${nombre} ingresado correctamente`
    };
}

// logicas para cargar 
Given('que existen los productos cuando se agrega la tarea con {string}, {int}, {int} y {string} para el producto {string}', function(nombreTarea, orden, tiempo, tipoEquipo, nombreProductoActualizar) {
    this.nombreTarea = nombreTarea;
    this.orden = orden;
    this.tiempo = tiempo;
    this.tipoEquipo = tipoEquipo;
    this.nombreProductoActualizar = nombreProductoActualizar;
});

When('presiono el botón de guardar tarea', async function() {
    const newTarea = {
        nombre: this.nombreTarea,
        orden: this.orden,
        tiempo: this.tiempo,
        tipoEquipo: this.tipoEquipo
    };

    const producto = productosArray[this.nombreProductoActualizar];

    producto.tareas.push(newTarea);

    this.response = await simAgregarTarea(this.nombreProductoActualizar, newTarea);
});

Then('se espera el siguientes status {int} con la siguiente respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});

async function simAgregarTarea(producto, tarea) {
    const prod = productosArray[producto];

    if (!prod) {
        throw new Error(`Producto ${producto} no encontrado`);
    }

    prod.tareas.push(tarea);

    return {
        status: 200,
        message: `Producto ${producto} actualizado correctamente`
    };
}