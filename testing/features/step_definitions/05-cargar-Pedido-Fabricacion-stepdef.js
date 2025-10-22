const assert = require('assert');
const { Given, When, Then } = require('@cucumber/cucumber');

const request = require('sync-request');
let newPedido = {};


Given('que existe el {string} y el cliente con {int}', function(producto, cuit) {
    // this.producto = producto;
    // this.cuit = cuit
});

When('se solicita generar un pedido al cliente {int} con fecha de pedido {string} para entregar en la fecha {string} la cantidad de {int} del producto {string}', function(cuit, fechaPedido, fechaEntrega, cantidad, producto) {
    try {
        // Busco el Cliente correspondiente por su cuil
        const getCliente = request('GET', `http://mrp-backend:8080/clientes/${cuit}`);
        const cliente = JSON.parse(getCliente.getBody('utf8')).data;
        if (getCliente.statusCode !== 200) {
            throw new Error(`El cliente con cuit ${cuit} no encontrado`);
        }
        
        // Busco el Producto correspondiente por su Nombre
        const getProducto = request('GET', `http://mrp-backend:8080/productos/${encodeURIComponent(producto)}`);
        const productoData = JSON.parse(getProducto.getBody('utf8')).data;

        if (getProducto.statusCode !== 200) {
            throw new Error(`El producto con nombre ${producto} no encontrado`);
        }

        // Creo el pedido para el cliente
        newPedido = {
            fecha_pedido: fechaPedido,
            fecha_entrega: fechaEntrega,
            cantidad: cantidad,
            cliente: {
                id: cliente.id
            },
            ordenesDeTrabajo: [],
            producto: {
                id: productoData.id
            },
            estado: "PENDIENTE"
        };
        
    }
    catch (error) {
        console.log(error.message);   
    }
    
    // Posteo el pedido
    const postPedido = request('POST', 'http://mrp-backend:8080/pedidos', {
        json: newPedido
    });

    this.response = {
        jsonBody: postPedido.getBody('utf8')
    };
});

Then('se obtiene el siguiente {int} con la {string}', function(expectedStatus, expectedMessage) {
    assert.strictEqual(JSON.parse(this.response.jsonBody).status, expectedStatus);
    assert.strictEqual(JSON.parse(this.response.jsonBody).message, expectedMessage);
});

// nesesito cargar:
// Clientes
// Tipo equipo
// Productos y tareas
// Pedidos de fabricacion