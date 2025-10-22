package unpsjb.labprog.backend.presenter;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import unpsjb.labprog.backend.model.TipoEquipo;
import unpsjb.labprog.backend.business.TipoEquipo_Service;
import unpsjb.labprog.backend.Response;

@RestController
@RequestMapping("tiposequipo")

public class TipoEquipo_Presenter {
    @Autowired
    
    TipoEquipo_Service tipoEquipo_Service;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(tipoEquipo_Service.findAll());
    }

    @RequestMapping(value = "/{code}", method = RequestMethod.GET)
    public ResponseEntity<Object> findByCode(@PathVariable("code") String code) {
        TipoEquipo anTipoEquipoOrNull = tipoEquipo_Service.findByCode(code);
        return (anTipoEquipoOrNull != null)
            ? Response.ok(anTipoEquipoOrNull)
            : Response.notFound("El tipo equipo con codigo: \"" + code + "\" no encontrado");
    }

    @RequestMapping(value = "/search/{term}", method = RequestMethod.GET)
    public ResponseEntity<Object> search(@PathVariable("term") String term) {
        return Response.ok(tipoEquipo_Service.search(term));
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody TipoEquipo newTipoEquipo) {
        if (newTipoEquipo.getId() != 0) {
            return Response.error(newTipoEquipo, "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(tipoEquipo_Service.save(newTipoEquipo), "Tipo de equipo " + newTipoEquipo.getNombre() + " registrado correctamente");
    }

    @RequestMapping(method = RequestMethod.PUT)
    public ResponseEntity<Object> update(@RequestBody TipoEquipo aTipoEquipo) {
        if (aTipoEquipo.getId() <= 0) {
            return Response.error(aTipoEquipo,
                "Debe especificar un cliente valido para poder modificarlo");
        }
        return Response.ok(tipoEquipo_Service.save(aTipoEquipo));
    }

    @RequestMapping(value = "/{nombre}", method = RequestMethod.DELETE)
    public ResponseEntity<Object> delete(@PathVariable("nombre") String nombre) {
        tipoEquipo_Service.delete(nombre);
        return Response.ok("El Tipo Equipo con nombre: " + nombre + " fue eliminado exitosamente");
    }
}
