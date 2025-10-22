# language: es

@Cliente

Característica: Cargar nuevo cliente 
    Un nuevo cliente quiere hacer un pedido de fabricacion de un producto

Esquema del escenario: Se ingresan los datos del cliente
    Dado que se ingresa la razon social "<razonSocial>" y el cuit <cuit> del cliente.
    Cuando Clickeo el boton "Guardar Cliente"
    Entonces se espera el siguiente status <status> con el siguiente mensaje "<respuesta>"

    Ejemplos:
    | razonSocial         | cuit       | status | respuesta |
    | Cosmos Cerramientos | 1000000001 |   200  | Cliente Cosmos Cerramientos (1000000001) registrado correctamente | 
    | ALUAR               | 2000000002 |   200  | Cliente ALUAR (2000000002) registrado correctamente | 
    | Metalurgica Daniele | 3000000003 |   200  | Cliente Metalurgica Daniele (3000000003) registrado correctamente | 
    | Estaban             | 4000000004 |   200  | Cliente Estaban (4000000004) registrado correctamente | 
    | San Carlos          | 5000000005 |   200  | Cliente San Carlos (5000000005) registrado correctamente | 
