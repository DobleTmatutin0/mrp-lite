package unpsjb.labprog.backend.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PedidoFabricacion")

@Getter
@Setter
@NoArgsConstructor

public class PedidoFabricacion {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PedidoFabricacion_id_seq")
    @SequenceGenerator(name = "PedidoFabricacion_id_seq", sequenceName = "PedidoFabricacion_seq", initialValue = 1000, allocationSize = 1)
    private long id;

    private LocalDate fecha_pedido;
    private LocalDate fecha_entrega;
    private int cantidad;

    @ManyToOne
    private Cliente cliente;
    
    @OneToMany
    @JoinColumn(name = "pedido_id")
    private List<OrdenTrabajo> ordenesDeTrabajo;

    @ManyToOne
    private Producto producto;

    @Enumerated(EnumType.STRING)
    private Estado estado;
    
}

