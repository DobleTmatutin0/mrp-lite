package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import unpsjb.labprog.backend.model.PedidoFabricacion;

@Service

public class PedidoFabricacion_Service {
    @Autowired
    PedidoFabricacion_Repository pedidoFabricacion_Repository;
    
    public List<PedidoFabricacion> findAll() {
        List<PedidoFabricacion> result = new ArrayList<>();
        pedidoFabricacion_Repository.findAll().forEach(pedidoFabriacion -> result.add(pedidoFabriacion));
        return result;   
    }

    @Transactional
    public PedidoFabricacion save(PedidoFabricacion newPedido) {
        return pedidoFabricacion_Repository.save(newPedido);
    }
}
