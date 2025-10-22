package unpsjb.labprog.backend.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Equipo")

@Getter
@Setter
@NoArgsConstructor

public class Equipo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "equipo_id_seq")
    @SequenceGenerator(name = "equipo_id_seq", sequenceName = "equipo_seq", initialValue = 1000, allocationSize = 1)
    private int id;

    @Column(unique = true)
    private String codigo;

    private int capacidad;

    @ManyToOne
    private TipoEquipo tipoEquipo;
    
    @OneToMany(mappedBy = "equipo")
    @JsonBackReference
    private List<Planificacion> planificaciones;

}
