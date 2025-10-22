package unpsjb.labprog.backend.business;

import java.time.LocalDateTime;
import java.util.*;

import unpsjb.labprog.backend.model.Equipo;
import unpsjb.labprog.backend.model.Hueco;

public class HuecosPorEquipo {

    private Map<Equipo, List<Hueco>> huecosPorEquipo;

    public HuecosPorEquipo(List<Hueco> todosLosHuecos) {
        huecosPorEquipo = new HashMap<>();
        for (Hueco h : todosLosHuecos) {
            huecosPorEquipo.computeIfAbsent(h.getEquipo(), k -> new ArrayList<>()).add(h);
        }

        // Ordenar los huecos por inicio para cada equipo
        for (List<Hueco> lista : huecosPorEquipo.values()) {
            lista.sort(Comparator.comparing(Hueco::getInicio));
        }
    }

    public Optional<Hueco> buscarHuecoDisponible(Equipo equipo, LocalDateTime inicioMinimo, int duracionMinutos) {
        List<Hueco> listaHuecos = huecosPorEquipo.getOrDefault(equipo, Collections.emptyList());

        for (Hueco h : listaHuecos) {
            LocalDateTime inicioReal = h.getInicio().isBefore(inicioMinimo) ? inicioMinimo : h.getInicio();
            LocalDateTime finReal = inicioReal.plusMinutes(duracionMinutos);

            if (!finReal.isAfter(h.getFin())) {
                return Optional.of(h);
            }
        }

        return Optional.empty();
    }

    public void consumir(Hueco hueco, LocalDateTime inicio, LocalDateTime fin) {
        List<Hueco> lista = huecosPorEquipo.get(hueco.getEquipo());
        if (lista == null) return;

        lista.remove(hueco);

        if (hueco.getInicio().isBefore(inicio)) {
            lista.add(new Hueco(hueco.getEquipo(), hueco.getInicio(), inicio));
        }

        if (fin.isBefore(hueco.getFin())) {
            lista.add(new Hueco(hueco.getEquipo(), fin, hueco.getFin()));
        }

        // Ordenar huecos nuevamente (siempre mantener ordenado)
        lista.sort(Comparator.comparing(Hueco::getInicio));
    }

    public Optional<Hueco> buscarHuecoHaciaAtras(Equipo equipo, LocalDateTime finMaximo, int duracionMinutos) {
        List<Hueco> listaHuecos = huecosPorEquipo.getOrDefault(equipo, Collections.emptyList());
        
        for (Hueco h : listaHuecos) {
            // Solo considerar huecos cuyo fin no sea después del fin deseado
            if (h.getFin().isAfter(finMaximo)) continue;
        
            LocalDateTime posibleFin = finMaximo.isBefore(h.getFin()) ? finMaximo : h.getFin();
            LocalDateTime posibleInicio = posibleFin.minusMinutes(duracionMinutos);
        
            if (!posibleInicio.isBefore(h.getInicio())) {
                return Optional.of(h);
            }
        }
    
        return Optional.empty();
    }

    public void consumirDesdeAtras(Hueco hueco, LocalDateTime inicio, LocalDateTime fin) {
        List<Hueco> lista = huecosPorEquipo.get(hueco.getEquipo());
        if (lista == null) return;

        lista.remove(hueco);

        if (hueco.getInicio().isBefore(inicio)) {
            lista.add(new Hueco(hueco.getEquipo(), hueco.getInicio(), inicio));
        }

        if (fin.isBefore(hueco.getFin())) {
            lista.add(new Hueco(hueco.getEquipo(), fin, hueco.getFin()));
        }

        lista.sort(Comparator.comparing(Hueco::getInicio));
    }

}
