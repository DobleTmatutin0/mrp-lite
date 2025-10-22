# language: es

Característica: administra planificación de pedidos de fabricación
   Planifica, replanifica pedidos planificados y nuevos generados

Esquema del escenario: Planificación sobre un taller seleccionado de un pedido PE
   Dado el Pedido con <cuit> "<fechaPedido>" "<fechaEntrega>" "<producto>" <cantidad>
   Y el taller para fabricar "<taller>"
   Y tomando como base de planificación la fecha Pedido "<fechaPedido>"
   Cuando se solicita planificar con esquema de Pronta Entregar
   Entonces se obtiene el status <status> y la rta "<respuesta>"

   Ejemplos:

   | cuit       | fechaPedido  | fechaEntrega | cantidad | producto        | taller | status | respuesta                                                   |
   | 1000000001 |  2023-05-04  |  2023-05-29  |    3     | nariz escalera  | este   |  200   | Producto planificado pronta entrega en taller correctamente |



Esquema del escenario: Planificación sobre un taller seleccionado de un pedido EDF
   Dado el pedido con <cuit> "<fechaPedido>" "<fechaEntrega>" "<producto>" <cantidad>
   Y el Taller para fabricar: "<taller>"
   Y tomando como base de planificación la sig fecha "<fechaEntrega>"
   Cuando se solicita planificar con Entrega Tardía EDF
   Entonces se obtiene el Status: <status> y la Respuesta: "<respuesta>"

   Ejemplos:

   | cuit       | fechaPedido  | fechaEntrega | cantidad | producto        | taller  | status | respuesta                                                   |
   | 1000000001 |  2023-05-04  |  2023-05-29  |    3     | prod prueba 2   | este    | 200    | Producto planificado entrega tardia en taller correctamente |
