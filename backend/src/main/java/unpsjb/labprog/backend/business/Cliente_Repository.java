package unpsjb.labprog.backend.business;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

import unpsjb.labprog.backend.model.Cliente;

@Repository

public interface Cliente_Repository extends CrudRepository<Cliente, Integer> {
    // Default methods from CurdRepository

    @Query("SELECT c FROM Cliente AS c WHERE c.cuit = ?1")
    Optional<Cliente> findByCuit(long cuit);
    
}
