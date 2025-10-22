const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');


// se crean los Productos

Given('que se ingresa el nuevo producto con {string}', function(nombreProducto) {
    this.nombreProducto = nombreProducto;
});

When('presiono el botón de guardar producto', async function() {
    const newProducto = {
        nombre: this.nombreProducto,
        tareas: []
    };

    const postResponse = request('POST', 'http://mrp-backend:8080/productos', {
        json: newProducto
    });

    this.response = {
        jsonBody: postResponse.getBody('utf8')
    };
});

Then('se espera el siguientes status {int} con la sig respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(JSON.parse(this.response.jsonBody).status, expectedStatus);
    assert.strictEqual(JSON.parse(this.response.jsonBody).message, expectedMessage);
});


// Se agregan Tareas a los productos

Given('que existen los productos cuando se agrega la tarea con {string}, {int}, {int} y {string} para el producto {string}', function(nombreTarea, orden, tiempo, tipoEquipo, nombreProductoActualizar) {
    this.nombreTarea = nombreTarea;
    this.orden = orden;
    this.tiempo = tiempo;
    this.tipoEquipo = tipoEquipo;
    this.nombreProductoActualizar = nombreProductoActualizar;

    
    try {
        // Busco el Producto correspondiente por su nombre (find by code)
        const nombreCodificado = encodeURIComponent(this.nombreProductoActualizar);
        const answerProducto = request('GET', `http://mrp-backend:8080/productos/${nombreCodificado}`);        const productoToUpdate = JSON.parse(answerProducto.getBody('utf8')).data;
        if (answerProducto.statusCode !== 200) {
            throw new Error(`Producto no encontrado: ${this.nombreProductoActualizar}`);
        }
        
        // Busco el tipoEquipo correspondiente por su codigo (find by code)
        const answerTipoEquipo = request('GET', `http://mrp-backend:8080/tiposequipo/${this.tipoEquipo}`);
        const tipoEquipoData = JSON.parse(answerTipoEquipo.getBody('utf8')).data;
        if (answerTipoEquipo.statusCode !== 200) {
            throw new Error(`Tipo Equipo no encontrado: ${this.tipoEquipo}`, error);        
        }

       // Creo la tarea que voy a agregar al producto
        const newTarea = {
            nombre: this.nombreTarea,
            orden: this.orden,
            tiempo: this.tiempo,
            tipoEquipo: {
                id: tipoEquipoData.id
            }
        };
    
        // Agrego la tarea al producto
        productoToUpdate.tareas.push(newTarea);
        this.updatedProducto = productoToUpdate;
    }
    catch (error) {
        console.log(error.message);
    }
});

When('presiono el botón de guardar tarea', async function() {
    const putResponse = request('PUT', 'http://mrp-backend:8080/productos', {
        json: this.updatedProducto
    });

    this.response = {
        jsonBody: putResponse.getBody('utf8')
    };
});

Then('se espera el siguientes status {int} con la siguiente respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(JSON.parse(this.response.jsonBody).status, expectedStatus);
    assert.strictEqual(JSON.parse(this.response.jsonBody).message, expectedMessage);
});
