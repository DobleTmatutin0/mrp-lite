package unpsjb.labprog.backend.presenter;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;

import unpsjb.labprog.backend.business.Planificacion_Service;
import unpsjb.labprog.backend.model.PedidoFabricacion;
import unpsjb.labprog.backend.Response;

@RestController
@RequestMapping("planificaciones")

public class Planificacion_Presenter {
    @Autowired
    Planificacion_Service planificacion_Service;
    
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(planificacion_Service.findAll());
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(
        @RequestBody PedidoFabricacion aPedido,
        @RequestParam String tallerCodigo,
        @RequestParam(defaultValue = "false") boolean esEntregaTardia) { // PROVISORIO PARA SIEMPRE
            try { 
                if (esEntregaTardia) {
                    return Response.ok(planificacion_Service.planificarV2(aPedido, tallerCodigo, esEntregaTardia),
                        "Producto planificado entrega tardia en taller correctamente"
                    );
                }
                else {
                    return Response.ok(planificacion_Service.planificarV2(aPedido, tallerCodigo, esEntregaTardia),
                        "Producto planificado pronta entrega en taller correctamente"
                    );
                }
            }
            catch (NullPointerException e) {
                e.printStackTrace(); // te muestra en consola la causa
                return Response.error(null, "Error inesperado: campo nulo en la planificación");
            }
            catch (Exception e) {
                e.printStackTrace(); // te muestra en consola la causa
                System.out.println("ERROR: " + e.getMessage());
                return Response.error(null, "Error al planificar el producto");
            }
            
    }

}
