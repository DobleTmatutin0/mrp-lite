package unpsjb.labprog.backend.presenter;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import unpsjb.labprog.backend.Response;
import unpsjb.labprog.backend.business.Cliente_Service;
import unpsjb.labprog.backend.model.Cliente;

@RestController
@RequestMapping("clientes")

public class Cliente_Presenter {
    @Autowired

    Cliente_Service cliente_Service;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(cliente_Service.findAll());
    }

    @RequestMapping(value = "/{cuit}", method = RequestMethod.GET)
    public ResponseEntity<Object> findByCuit(@PathVariable("cuit") long code) {
        Cliente aClienteOrNull = cliente_Service.findByCuit(code);
        return (aClienteOrNull != null)
            ? Response.ok(aClienteOrNull)
            : Response.notFound("El cliente con el cuit: \"" + code + "\" no encontrado");
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody Cliente newCliente) {
        if (newCliente.getId() != 0) {
            return Response.error(newCliente,
                "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(cliente_Service.save(newCliente),
            "Cliente " + newCliente.getRazon_social() + " (" + newCliente.getCuit() + ") " + "registrado correctamente");
    }

    @RequestMapping(method = RequestMethod.PUT)
    public ResponseEntity<Object> update(@RequestBody Cliente aCliente) {
        if (aCliente.getId() <= 0) {
            return Response.error(aCliente,
                "Debe especificar un cliente valido para poder modificarlo");
        }
        return Response.ok(cliente_Service.save(aCliente));
    }

    @RequestMapping(value = "/{cuit}", method = RequestMethod.DELETE)
    public ResponseEntity<Object> delete(@PathVariable("cuit") long cuit) {
        cliente_Service.delete(cuit);
        return Response.ok("El cliente con cuit: " + cuit + " fue borrado exitosamente");
    }
}
