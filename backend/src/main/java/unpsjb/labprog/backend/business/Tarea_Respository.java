package unpsjb.labprog.backend.business;

import org.springframework.data.repository.CrudRepository;

import unpsjb.labprog.backend.model.Tarea;

public interface Tarea_Respository extends CrudRepository<Tarea, Integer> {
    // Default methods from CrudRepository
    
}
