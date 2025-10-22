const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');

Given('que se ingresa el tipo de equipo con nombre: {string}.', function(nombre) {
    this.nombre = nombre;
});

When('Clickeo el boton "Guardar TipoEquipo"', async function() {
    const newTipoEquipo = {
        nombre: this.nombre
    };

    const postResponse = request('POST', 'http://mrp-backend:8080/tiposequipo', {
        json: newTipoEquipo
    });

    this.response = {
        status: postResponse.statusCode,
        jsonBody: postResponse.getBody('utf8')
    };
});

Then('se esperar el siguiente status {int} con el siguiente mensaje {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);

    const parsedResponse = JSON.parse(this.response.jsonBody);
    assert.strictEqual(parsedResponse.message, expectedMessage);
});
