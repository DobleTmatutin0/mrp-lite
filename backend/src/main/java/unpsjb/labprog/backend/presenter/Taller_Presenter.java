package unpsjb.labprog.backend.presenter;

import unpsjb.labprog.backend.model.Taller;
import unpsjb.labprog.backend.business.Taller_Service;
import unpsjb.labprog.backend.Response;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("talleres")

public class Taller_Presenter {
    @Autowired
    Taller_Service taller_Service;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(taller_Service.findAll());
    }

    @RequestMapping(value = "/{code}", method = RequestMethod.GET)
    public ResponseEntity<Object> findByCode(@PathVariable("code") String code) {
        Taller aTallerOrNull = taller_Service.findByCode(code);
        return (aTallerOrNull != null)
            ? Response.ok(aTallerOrNull)
            : Response.notFound("El taller con codigo: \"" + code + "\" no encontrado");
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody Taller newTaller) {
        if (newTaller.getId() != 0) {
            return Response.error(newTaller,
                "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(taller_Service.save(newTaller),
            "Taller " + newTaller.getCodigo() + " ingresado correctamente");
    }

    @RequestMapping(method = RequestMethod.PUT)
    public ResponseEntity<Object> update(@RequestBody Taller updatedTaller) {
        if (updatedTaller.getId() <= 0) {
            return Response.error(updatedTaller,
                "El tallar que desea actualizar no pudo ser encontrado");
        }
        return Response.ok(taller_Service.save(updatedTaller),
            "Taller " + updatedTaller.getCodigo() + " actualizado correctamente");
    }

    @RequestMapping(value = "/{codigo}", method = RequestMethod.DELETE)
    public ResponseEntity<Object> delete(@PathVariable("codigo") String codigo) {
        taller_Service.delete(codigo);
        return Response.ok("El Taller con codifo: " + codigo + " fue borrado exitosamente");
    }
}
