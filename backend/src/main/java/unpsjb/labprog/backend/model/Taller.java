package unpsjb.labprog.backend.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Taller")

@Getter
@Setter
@NoArgsConstructor

public class Taller {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "taller_id_seq")
    @SequenceGenerator(name = "taller_id_seq", sequenceName = "taller_seq", initialValue = 1000, allocationSize = 1)
    private int id;

    @Column(unique = true, nullable = false)
    private String codigo;

    private String nombre;

    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "taller_id")
    private List<Equipo> equipos;
}
// url encodign/decodign
// comparar json buscar libreria