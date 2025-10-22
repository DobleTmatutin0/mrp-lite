package unpsjb.labprog.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Tarea")

@Getter
@Setter
@NoArgsConstructor

public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Tarea_id_seq")
    @SequenceGenerator(name = "Tarea_id_seq", sequenceName = "Tarea_seq", initialValue = 1000, allocationSize = 1)
    private int id;

    @Column(nullable = false)
    private String nombre;  

    @Column(nullable = false)
    private int orden;    
      
    private int tiempo;

    @ManyToOne
    private TipoEquipo tipoEquipo;
}
