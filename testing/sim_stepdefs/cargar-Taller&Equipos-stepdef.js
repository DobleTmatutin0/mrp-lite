const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');
const talleresArray = {};

Given('que se ingresa el nuevo taller con codigo {string} y nombre {string}', function(codigo, nombre) {
    this.codigo = codigo;
    this.nombre = nombre;
});

When('presiono el botón de "guardar taller"', async function() {
    const newTaller = {
        codigo: this.codigo,
        nombre: this.nombre,
        equipos: []
    };

    this.response = await sim(this.codigo, this.nombre);
});

Then('se espera el siguiente status {int} con la respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage)
});

async function sim(codigo, nombre) {
    talleresArray[codigo] = {
        codigo,
        nombre,
        equipos: []
    };
    
    return {
        status: 200,
        message: `Taller ${codigo} ingresado correctamente`
    };
}


Given('que existen los talleres cuando se agrega el equipo con {string} del {int} y {int} al taller {string}',
    function(codigoEquipo, tipoEquipo, capacidad, codigoTaller) {
        this.codigoEquipo = codigoEquipo;
        this.tipoEquipo = tipoEquipo;
        this.capacidad = capacidad;
        this.codigoTaller = codigoTaller;
});

When('presiono el botón de "guardar equipo en taller"', async function() {
    //tendria q hacer una el equipo por codigo pero lo dejo para depues 

    // si la busqueda falla creo el equipo:
    const newEquipo = {
        codigo: this.codigoEquipo,
        capacidad: this.capacidad,
        tipoEquipo: this.tipoEquipo //  codigo de la clase tipoEquipo
    };

    // taller agregar equipo (no se como, necesitaria un metodo para agregar equipos en el servicio?)

    this.response = await simTaller(this.codigoTaller, newEquipo);
});

Then('se espera el siguiente status {int} con la respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(this.response.message, expectedMessage)
});

async function simTaller(codigo, equipo) {
    const taller = talleresArray[codigo];

    if (!taller) {
        return {
            status: 404,
            message: `Taller ${codigo} no encontrado`
        };
    }

    taller.equipos.push(equipo);
    return {
        status: 200,
        message: `Taller ${codigo} actualizado correctamente`
    };
}