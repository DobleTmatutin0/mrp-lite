package unpsjb.labprog.backend.business;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import unpsjb.labprog.backend.model.Taller;

@Repository

public interface Taller_Repository extends CrudRepository<Taller, Integer> {
    // Default methods from CurdRepository

    @Query("SELECT t FROM Taller AS t WHERE t.codigo = ?1")
    Optional<Taller> findByCode(String code);
}