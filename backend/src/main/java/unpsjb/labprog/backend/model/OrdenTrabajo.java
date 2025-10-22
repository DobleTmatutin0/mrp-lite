package unpsjb.labprog.backend.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "OrdenDeTrabajo")

@Getter
@Setter

public class OrdenTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "OredenTrabajo_id_gen")
    @SequenceGenerator(name = "OredenTrabajo_id_gen", sequenceName = "OredenTrabajo_gen", initialValue = 1000, allocationSize = 1)
    private int numero;    

    @OneToMany(mappedBy = "ordenTrabajo", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Planificacion> planificaciones;
}
