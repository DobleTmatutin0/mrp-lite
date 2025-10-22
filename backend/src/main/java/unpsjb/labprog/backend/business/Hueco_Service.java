package unpsjb.labprog.backend.business;

import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

import java.util.Collections;
import java.util.Comparator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import unpsjb.labprog.backend.model.Hueco;
import unpsjb.labprog.backend.model.PedidoFabricacion;
import unpsjb.labprog.backend.model.Equipo;
import unpsjb.labprog.backend.model.Planificacion;

@Service

public class Hueco_Service {
    
    @Autowired
    Planificacion_Repository planificacion_Repository;

    public List<Hueco> findHuecosEnEquipo(Equipo aEquipo, PedidoFabricacion aPedido) {
        LocalDateTime inicioPlanificacion = aPedido.getFecha_pedido().atStartOfDay();
        LocalDateTime finPlanificacion = aPedido.getFecha_entrega().atStartOfDay();

        List<Planificacion> planificaciones = planificacion_Repository
            .findPlanificacionesEnVentanaDeTiempo(
                aEquipo.getCodigo(),
                inicioPlanificacion,
                finPlanificacion).orElse(Collections.emptyList());

        List<Hueco> huecos = new ArrayList<>();

        if (planificaciones.isEmpty()) {
            huecos.add(new Hueco(aEquipo, inicioPlanificacion, finPlanificacion));
            return huecos;
        }

        planificaciones.sort(Comparator.comparing(Planificacion::getInicio)); // borrar ? 

        // Hueco inicial
        if (inicioPlanificacion.isBefore(planificaciones.getFirst().getInicio())) {
            huecos.add(new Hueco(aEquipo, inicioPlanificacion, planificaciones.getFirst().getInicio()));
        }

        // Huecos intermedios
        for (int i = 0; i < planificaciones.size() - 1; i++) {
            Planificacion actual = planificaciones.get(i);
            Planificacion siguiente = planificaciones.get(i + 1);

            if (actual.getFin().isBefore(siguiente.getInicio())) {
                huecos.add(new Hueco(aEquipo, actual.getFin(), siguiente.getInicio()));
            }
        }

        // Hueco final
        Planificacion ultima = planificaciones.getLast();
        if (ultima.getFin().isBefore(finPlanificacion)) {
            huecos.add(new Hueco(aEquipo, ultima.getFin(), finPlanificacion));
        }

        return huecos;
    }

}
