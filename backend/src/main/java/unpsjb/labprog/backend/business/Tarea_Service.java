package unpsjb.labprog.backend.business;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import unpsjb.labprog.backend.model.Tarea;

@Service

public class Tarea_Service {

    @Autowired

    Tarea_Respository tarea_Respository;
    
    // este metodo tiene sentido? tendria q ser las tareas de un
    // producto
    public List<Tarea> findAll() {
        List<Tarea> result = new ArrayList<>();
        tarea_Respository.findAll().forEach(tarea -> result.add(tarea));
        return result;
    }

    @Transactional
    public Tarea save(Tarea newTarea) {
        return tarea_Respository.save(newTarea);
    }

}
