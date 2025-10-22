const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');


// Busca la LISTA DE TALLERES
Given('el {string}', function(nombreProducto) {
    this.nombreProducto = nombreProducto;
});

When('se solicita recuperar la lista de talleres que cumple con la condición de fabricación '
+ 'ordenada alfabéticamente por código', function() {
    this.producto = request('GET', `http://mrp-backend:8080/productos/${encodeURIComponent(this.nombreProducto)}/talleresPertinentes`);
    
    const json = JSON.parse(this.producto.getBody('utf8'));
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    };

    this.talleresString = `[${(this.response.data || []).map(t => t.codigo).join(",")}]`;
});

Then('se obtiene la lista de {string} con {int} y {string}', function(expectedData, expectedStatus, expectedMessage) {
    assert.strictEqual(this.talleresString, expectedData);
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});


// Busca UN TALLER
Given('el {string} y la lista de talleres ordenada alfabéticamente por código', function(nombreProducto) {
    this.producto = request('GET', `http://mrp-backend:8080/productos/${encodeURIComponent(nombreProducto)}/tallerSeleccionado`);
});

When('se solicita recuperar el primer taller que cumple con la condición de fabricación', function() {
    const json = JSON.parse(this.producto.getBody('utf8'));
    this.response = {
        data: json.data,
        status: json.status,
        message: json.message
    }
    
    if (this.response.data === null) {
        this.response.data = "[]"
    }
});

Then('se obtiene el {string} con {int} y {string}', function(expectedData, expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.data, expectedData);
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage);
});

// 501 o 404??