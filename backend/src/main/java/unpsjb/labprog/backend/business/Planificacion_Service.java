package unpsjb.labprog.backend.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import unpsjb.labprog.backend.model.Equipo;
import unpsjb.labprog.backend.model.Hueco;
import unpsjb.labprog.backend.model.PedidoFabricacion;
import unpsjb.labprog.backend.model.Planificacion;
import unpsjb.labprog.backend.model.Producto;
import unpsjb.labprog.backend.model.Taller;
import unpsjb.labprog.backend.model.Tarea;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service

public class Planificacion_Service {

    @Autowired
    Planificacion_Repository planificacion_Repository;

    @Autowired
    Hueco_Service hueco_Service;

    @Autowired
    Producto_Service producto_Service;

    @Autowired
    Taller_Service taller_Service;

    private static final Logger logger = LoggerFactory.getLogger(Planificacion_Service.class);

    public List<Planificacion> findAll() {
        List<Planificacion> result = new ArrayList<>();
        planificacion_Repository.findAll().forEach(planificacion -> result.add(planificacion));
        return result;
    }

    @Transactional
    public Planificacion save(Planificacion aPlanificacion) {
        return planificacion_Repository.save(aPlanificacion);
    }

    // ***********
    // PLANIFICAR
    // ***********
    @Transactional
    public List<Planificacion> planificarV2(PedidoFabricacion aPedido, String aTallerCodigo, boolean esEntregaTardia) {
        List<Equipo> tallerEquipos = obtenerEquiposDe(taller_Service.findByCode(aTallerCodigo));
        List<Tarea> productoTareas = esEntregaTardia
            ? obtenerTareasEnOrdenDescendente(aPedido.getProducto())
            : obtenerTareasEnOrdenAscendente(aPedido.getProducto());

        LocalDateTime actual = esEntregaTardia
            ? aPedido.getFecha_entrega().atStartOfDay()
            : aPedido.getFecha_pedido().atStartOfDay();

        // 🔥 Cargar huecos UNA SOLA VEZ y compartirlos entre unidades
        Map<Equipo, HuecosPorEquipo> huecosPorEquipo = tallerEquipos.stream()
            .collect(Collectors.toMap(
                e -> e,
                e -> new HuecosPorEquipo(hueco_Service.findHuecosEnEquipo(e, aPedido))
            ));

        List<Planificacion> planificacionesTotales = new ArrayList<>();

        for (int i = 0; i < aPedido.getCantidad(); i++) {
            List<Planificacion> planificacionUnidad = calcularTiemposPlanificacion(
                productoTareas, tallerEquipos, huecosPorEquipo, aPedido, esEntregaTardia, actual
            );
            if (planificacionUnidad.isEmpty()) {
                throw new IllegalStateException("No se pudo planificar la unidad " + (i + 1) + ". Se cancela la planificación.");
            }

            if (esEntregaTardia) {
                actual = planificacionUnidad.get(planificacionUnidad.size() - 1).getInicio();
            } else {
                actual = planificacionUnidad.get(planificacionUnidad.size() - 1).getFin();
            }

            planificacionesTotales.addAll(planificacionUnidad);
        }

        planificacion_Repository.saveAll(planificacionesTotales);
        return planificacionesTotales;
    }



    // ***********
    // CALCULAR
    // ***********
    private List<Planificacion> calcularTiemposPlanificacion(
        List<Tarea> tareas,
        List<Equipo> equipos,
        Map<Equipo, HuecosPorEquipo> huecosPorEquipo,
        PedidoFabricacion pedido,
        boolean esEntregaTardia,
        LocalDateTime actualInicial
    ) {
        logger.info(">> Iniciando planificación de una unidad");
    
        List<Planificacion> result = new ArrayList<>();
        LocalDateTime actual = actualInicial;
    
        for (Tarea tarea : tareas) {
            logger.info("🔍 Buscando equipo para tarea '{}'", tarea.getNombre());
        
            Equipo equipoCompatible = equipos.stream()
                .filter(eq -> eq.getTipoEquipo().getId() == tarea.getTipoEquipo().getId())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No hay equipo compatible para la tarea: " + tarea.getNombre()));
        
            HuecosPorEquipo huecos = huecosPorEquipo.get(equipoCompatible);
        
            int duracion = ajustarTiempoPorCapacidad(equipoCompatible, tarea);
            LocalDateTime inicio, fin;
            Optional<Hueco> huecoOpt;
        
            if (esEntregaTardia) {
                huecoOpt = huecos.buscarHuecoHaciaAtras(equipoCompatible, actual.minusMinutes(1), duracion);
                if (huecoOpt.isEmpty()) {
                    logger.warn("No se encontró hueco hacia atrás para tarea '{}'", tarea.getNombre());
                    return Collections.emptyList();
                }
            
                Hueco hueco = huecoOpt.get();
                fin = actual.isBefore(hueco.getFin()) ? actual : hueco.getFin();
                inicio = fin.minusMinutes(duracion);
            
                if (inicio.isBefore(hueco.getInicio())) {
                    logger.warn("No hay espacio suficiente en hueco para tarea '{}'", tarea.getNombre());
                    return Collections.emptyList();
                }
            
                huecos.consumirDesdeAtras(hueco, inicio, fin);
                actual = inicio;
            
            } else {
                huecoOpt = huecos.buscarHuecoDisponible(equipoCompatible, actual, duracion);
                if (huecoOpt.isEmpty()) {
                    logger.warn("No se encontró hueco disponible para tarea '{}'", tarea.getNombre());
                    return Collections.emptyList();
                }
            
                Hueco hueco = huecoOpt.get();
                inicio = actual.isAfter(hueco.getInicio()) ? actual : hueco.getInicio();
                fin = inicio.plusMinutes(duracion);
            
                if (fin.isAfter(hueco.getFin())) {
                    logger.warn("No hay espacio suficiente en hueco para tarea '{}'", tarea.getNombre());
                    return Collections.emptyList();
                }
            
                huecos.consumirDesdeAtras(hueco, inicio, fin);
                actual = fin;
            }
        
            Planificacion plan = new Planificacion(inicio, fin, null, tarea, equipoCompatible);
            logger.info("✅ Planificada tarea '{}' desde {} hasta {}", tarea.getNombre(), inicio, fin);
            result.add(plan);
        }
    
        return result;
    }




    private List<Tarea> obtenerTareasEnOrdenAscendente(Producto aProducto) {
        List<Tarea> result = new ArrayList<>(aProducto.getTareas());
        Collections.sort(result, Comparator.comparingInt(Tarea::getOrden));
        return result;
    }

    private List<Tarea> obtenerTareasEnOrdenDescendente(Producto aProducto) {
        List<Tarea> result = new ArrayList<>(aProducto.getTareas());
        Collections.sort(result, Comparator.comparingInt(Tarea::getOrden).reversed());
        return result;
    }
    

    private List<Equipo> obtenerEquiposDe(Taller aTaller) {
        return new ArrayList<>(aTaller.getEquipos());
    }

    private int ajustarTiempoPorCapacidad(Equipo unEquipoCompatible, Tarea unaTareaAPlanificar) {
        // Ajustar duración por capacidad
        int capacidad = unEquipoCompatible.getCapacidad();
        int duracionOriginal = unaTareaAPlanificar.getTiempo(); // en minutos
        int duracionAjustada = (int) Math.ceil((double) duracionOriginal / capacidad); // redondeamos hacia arriba si es necesario
        return duracionAjustada;
    }

}
