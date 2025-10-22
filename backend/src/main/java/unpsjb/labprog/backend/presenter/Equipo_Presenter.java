package unpsjb.labprog.backend.presenter;

import unpsjb.labprog.backend.model.Equipo;
import unpsjb.labprog.backend.business.Equipo_Service;
import unpsjb.labprog.backend.Response;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("equipos")

public class Equipo_Presenter {
    @Autowired
    
    Equipo_Service equipo_Service;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(equipo_Service.findAll());
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody Equipo newEquipo) {
        if (newEquipo.getId() != 0) {
            return Response.error(newEquipo,
                "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(equipo_Service.save(newEquipo),
            "Equipo " + newEquipo.getCodigo() + " creado correctamente");
    }
}
