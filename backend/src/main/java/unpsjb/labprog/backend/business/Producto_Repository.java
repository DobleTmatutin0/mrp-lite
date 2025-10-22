package unpsjb.labprog.backend.business;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import unpsjb.labprog.backend.model.Producto;
import unpsjb.labprog.backend.model.Taller;

public interface Producto_Repository extends CrudRepository<Producto, Integer> {
    // Default methods from CrudRepository

    @Query("SELECT p FROM Producto AS p WHERE p.nombre = ?1")
    Optional<Producto> findByNombre(String nombre);

    // @Query("SELECT teNecesario FROM Producto AS p "
    //     + "JOIN  p.tareas AS t " 
    //     + "JOIN  t.tipoEquipo AS teNecesario " 
    //     + "WHERE p.id = :nombreProducto "
    //     + "AND teNecesario NOT IN ("
    //     + "SELECT DISTINCT teDisponible "
    //         + "FROM Equipo AS e "
    //         + "JOIN e.tipoEquipo teDisponible "
    //         + " WHERE e.taller.id = :tallerID)")

    @Query("SELECT t FROM Taller AS t "
        + "JOIN t.equipos AS e " 
        + "WHERE  e.tipoEquipo IN (" 
            + "SELECT tarea.tipoEquipo "
            + "FROM Producto AS p "
            + "JOIN p.tareas AS tarea "
            + "WHERE p.nombre = :nombreProducto"
        + ")"
        + "GROUP BY t "
        + "HAVING COUNT(DISTINCT e.tipoEquipo) = ("
            + "SELECT COUNT(DISTINCT tarea.tipoEquipo) "
            + "FROM Producto AS p " 
            + "JOIN p.tareas AS tarea "
            + "WHERE p.nombre = :nombreProducto"
            +") "
        + "ORDER BY t.nombre")
    Optional<List<Taller>> findTalleresAptosParaRealizarUnProducto(@Param("nombreProducto")String nombreProducto);

}
