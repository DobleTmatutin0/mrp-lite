const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');


// Se crean los talleres

Given('que se ingresa el nuevo taller con codigo {string} y nombre {string}', function(codigo, nombre) {
    this.codigo = codigo;
    this.nombre = nombre;
});

When('presiono el botón de "guardar taller"', async function() {
    const newTaller = {
        codigo: this.codigo,
        nombre: this.nombre,
        equipos: [] // inicializo la lista de equipos vacia
    };

    const postResponse = request('POST', 'http://mrp-backend:8080/talleres', {
        json: newTaller
    });

    this.response = {
        status: postResponse.statusCode,
        jsonBody: postResponse.getBody('utf8')
    };
});

Then('al agregar taller: se espera el siguiente status {int} con la respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);

    const parsedJsonBody = JSON.parse(this.response.jsonBody);
    assert.strictEqual(parsedJsonBody.message, expectedMessage);
});


// Se agregen equipos a los taller

Given('que existen los talleres cuando se agrega el equipo con {string} del {string} y {int} al taller {string}',
    function(codigoEquipo, tipoEquipo, capacidad, codigoTaller) {
        this.codigoEquipo = codigoEquipo;
        this.tipoEquipo = tipoEquipo;
        this.capacidad = capacidad;
        this.codigoTaller = codigoTaller;

        // Busco el taller correspondiente por codigo y obtengo toda la respuesta de la request
        const answerFromTallerFindByCode = request('GET', `http://mrp-backend:8080/talleres/${this.codigoTaller}`);
        // me quedo con la data del taller que quiero actualizar
        const tallerToUpdateData = JSON.parse(answerFromTallerFindByCode.getBody('utf8')).data;

        // Busco el tipo equipo correspondiente por codigo y obtengo toda la respuesta de la request
        const answerFromTipoEquipoFindByCode = request('GET', `http://mrp-backend:8080/tiposequipo/${this.tipoEquipo}`);
        
        // Si no lo encuentra, lanza un error
        if (answerFromTipoEquipoFindByCode.statusCode !== 200) {
            throw new Error(`Tipo de equipo no encontrado: "${this.tipoEquipo}". Status: ${answerFromTipoEquipoFindByCode.statusCode}`);
        }
        
        // me quedo con la data del tipo equipo que quiero actualizar
        const tipoEquipoData = JSON.parse(answerFromTipoEquipoFindByCode.getBody('utf8')).data;

        // Creo el equipo que voy a agregar al taller
        const newEquipo = {
            codigo: this.codigoEquipo,
            capacidad: this.capacidad,
            tipoEquipo: {
                id: tipoEquipoData.id
            }
        };


        if (!tallerToUpdateData.equipos) {
            tallerToUpdateData.equipos = [];
        }
        // Agrego el equipo al tallar correspondiente
        tallerToUpdateData.equipos.push(newEquipo);

        // Creo una variable para guardar el taller ya actualizado con el equipo
        this.updatedTaller = tallerToUpdateData;
    }
);

When('presiono el botón de "guardar equipo en taller"', async function() {
    const updateResponse = request('PUT', 'http://mrp-backend:8080/talleres', {
        json: this.updatedTaller
    });

    this.response = {
        status: updateResponse.statusCode,
        jsonBody: updateResponse.getBody('utf8')
    };

});

Then('al agregar equipo: se espera el siguiente status {int} con la respuesta {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(this.response.status, expectedStatus);
    assert.strictEqual(JSON.parse(this.response.jsonBody).message, expectedMessage);
});
