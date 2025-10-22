package unpsjb.labprog.backend.business;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import unpsjb.labprog.backend.model.Equipo;

@Repository

public interface Equipo_Repository extends CrudRepository<Equipo, Integer> {
    // Default methods from CrudRepository

}