const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');

Given('que se ingresa la razon social {string} y el cuit {int} del cliente.', function (razonSocial, cuit) {
    this.razonSocial = razonSocial;
    this.cuit = cuit;
});

When('Clickeo el boton "Guardar Cliente"', async function() {
    const newCliente = {
        razon_social: this.razonSocial,
        cuit: this.cuit
    };

    const postResponse = request('POST', 'http://mrp-backend:8080/clientes', {
        json: newCliente
    });

    this.response = {
        status: postResponse.statusCode,
        jsonBody: postResponse.getBody('utf8')
    };

});

Then('se espera el siguiente status {int} con el siguiente mensaje {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    
    const parsedResponse = JSON.parse(this.response.jsonBody);
    assert.strictEqual(parsedResponse.message, expectedMessage);
});
