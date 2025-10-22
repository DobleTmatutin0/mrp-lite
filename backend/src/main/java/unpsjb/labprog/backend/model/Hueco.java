package unpsjb.labprog.backend.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Hueco {
    private Equipo equipo;
    private LocalDateTime inicioHueco;
    private LocalDateTime finHueco;
    private Duration gap;
    
    public Hueco(Equipo equipo, LocalDateTime inicio, LocalDateTime fin) {
        this.equipo = equipo;
        this.inicioHueco = inicio;
        this.finHueco = fin;
        this.gap = Duration.between(inicio, fin);
    }

    // getters
    public Equipo getEquipo() { return equipo; }

    public LocalDateTime getInicio() { return inicioHueco; }

    public LocalDateTime getFin() { return finHueco; }

    public Duration getGap() { return gap; }

}
