# language: es

@TipoEquipo

Característica: Gestion de las herramientas de taller
    Se agrega un nuevo tipo de equipo para utilizar en el taller.

Esquema del escenario: Nuevo tipo de equipo para asignar a talleres
    Dado que se ingresa el tipo de equipo con nombre: "<nombre>".
    Cuando Clickeo el boton "Guardar TipoEquipo"
    Entonces se esperar el siguiente status <status> con el siguiente mensaje "<respuesta>"

    Ejemplos:
    |      nombre       | status | respuesta                      |
    | sierra            |  200   | Tipo de equipo sierra registrado correctamente |
    | lijadora de banda |  200   | Tipo de equipo lijadora de banda registrado correctamente | 
    | mesa ensamblado   |  200   | Tipo de equipo mesa ensamblado registrado correctamente |
    | fresadora         |  200   | Tipo de equipo fresadora registrado correctamente |
    | Cepillo Garlopa   |  200   | Tipo de equipo Cepillo Garlopa registrado correctamente |
    | dobladora         |  200   | Tipo de equipo dobladora registrado correctamente |
    | amoladora         |  200   | Tipo de equipo amoladora registrado correctamente |
    | soldadora         |  200   | Tipo de equipo soldadora registrado correctamente |
