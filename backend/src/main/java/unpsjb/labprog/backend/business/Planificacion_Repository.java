package unpsjb.labprog.backend.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import unpsjb.labprog.backend.model.Planificacion;

@Repository

public interface Planificacion_Repository extends CrudRepository<Planificacion, Long> {
    // Default methods from CrudRepository

    @Query ("SELECT p FROM Planificacion AS p "
        + "WHERE p.equipo.codigo = :codigoEquipo "
        + "AND p.inicio <= :finPlanificacion "
        + "AND p.fin <= :inicioPlanificacion")
    Optional<List<Planificacion>>  findPlanificacionesEnVentanaDeTiempo(
        @Param("codigoEquipo") String codigoEquipo,
        @Param("inicioPlanificacion") LocalDateTime inicioPlanificacion,
        @Param("finPlanificacion") LocalDateTime finPlanificacion);
        
}
