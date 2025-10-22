package unpsjb.labprog.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TipoEquipo")

@Getter
@Setter
@NoArgsConstructor

public class TipoEquipo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipo_equipo_id_seq")
    @SequenceGenerator(name = "tipo_equipo_id_seq", sequenceName = "tipo_equipo_seq", initialValue = 1000, allocationSize = 1)
    private int id;

    @Column(nullable = false, unique = true)
    private String nombre;
}

// Faltan relaciones