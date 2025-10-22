package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import unpsjb.labprog.backend.model.TipoEquipo;

@Repository

public interface TipoEquipo_Repository extends CrudRepository<TipoEquipo, String> {
    // Default methods from CrudRepository
    
    @Query("SELECT te FROM TipoEquipo AS te WHERE te.nombre = ?1")
    Optional<TipoEquipo> findByCode(String code);

    @Query("SELECT te FROM TipoEquipo AS te WHERE UPPER(te.nombre) LIKE :tipoEquipoNombre")
    List<TipoEquipo> search(@Param("tipoEquipoNombre")String tipoEquipoNombre);
}