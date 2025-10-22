package unpsjb.labprog.backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Planificacion")

@Getter
@Setter
@NoArgsConstructor

public class Planificacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Planificacion_id_seq")
    @SequenceGenerator(name = "Planificacion_id_seq", sequenceName = "Planificacion_seq", initialValue = 1000, allocationSize = 1)
    private long id;


    private LocalDateTime inicio;
    private LocalDateTime fin;    

    @ManyToOne
    @JoinColumn(name = "orden_trabajo_id", nullable = true) // cambiar a false despues
    private OrdenTrabajo ordenTrabajo;

    @ManyToOne
    @JoinColumn(name = "tarea_id")
    private Tarea tarea;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;


    public Planificacion(LocalDateTime inicio, LocalDateTime fin,
        OrdenTrabajo ordenTrabajo, Tarea tarea, Equipo equipo) {
            this.inicio = inicio;
            this.fin = fin;
            this.ordenTrabajo = ordenTrabajo;
            this.tarea = tarea;
            this.equipo = equipo;
    }
}
