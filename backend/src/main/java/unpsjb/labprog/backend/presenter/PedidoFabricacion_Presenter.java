package unpsjb.labprog.backend.presenter;

import unpsjb.labprog.backend.Response;
import unpsjb.labprog.backend.business.PedidoFabricacion_Service;
import unpsjb.labprog.backend.model.PedidoFabricacion;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("pedidos")

public class PedidoFabricacion_Presenter {
    @Autowired
    PedidoFabricacion_Service pedidoFabricacion_Service;
    
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(pedidoFabricacion_Service.findAll());
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody PedidoFabricacion newPedido) {
        if (newPedido.getId() != 0) {
            return Response.error(newPedido,
                "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(pedidoFabricacion_Service.save(newPedido),
            "Pedido de fabricación generado correctamente");
    }
}
