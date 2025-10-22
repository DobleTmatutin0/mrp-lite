package unpsjb.labprog.backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Producto")

@Getter
@Setter
@NoArgsConstructor

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Producto_id_seq")
    @SequenceGenerator(name = "Producto_id_seq", sequenceName = "Producto_seq", initialValue = 1000, allocationSize = 1)
    private long Id;

    @Column(nullable = false, unique = true)
    private String nombre;
    
    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "producto_id")
    private List<Tarea> tareas;
}
