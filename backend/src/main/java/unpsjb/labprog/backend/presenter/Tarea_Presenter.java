package unpsjb.labprog.backend.presenter;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import unpsjb.labprog.backend.Response;
import unpsjb.labprog.backend.business.Tarea_Service;
import unpsjb.labprog.backend.model.Tarea;

@RestController
@RequestMapping("tareas")

public class Tarea_Presenter {
    @Autowired
    
    Tarea_Service tarea_Service;
    
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(tarea_Service.findAll());
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody Tarea newTarea) {
        if (newTarea.getId() != 0) {
            return Response.error(newTarea,
            "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(tarea_Service.save(newTarea),
            "Tarea " + newTarea.getNombre() + " creada correctamente");
    }
}
