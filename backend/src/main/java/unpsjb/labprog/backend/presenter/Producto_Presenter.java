package unpsjb.labprog.backend.presenter;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import unpsjb.labprog.backend.Response;
import unpsjb.labprog.backend.business.Producto_Service;
import unpsjb.labprog.backend.model.Producto;
import unpsjb.labprog.backend.model.Taller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("productos")

public class Producto_Presenter {
    @Autowired
    Producto_Service producto_Service;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Object> findAll() {
        return Response.ok(producto_Service.findAll());
    }

    @RequestMapping(value = "/{nombre}", method = RequestMethod.GET)
    public ResponseEntity<Object> findByCode(@PathVariable("nombre") String nombre) {
        Producto aProductoOrNull = producto_Service.findByNombre(nombre);
        return (aProductoOrNull != null)
            ? Response.ok(aProductoOrNull)
            : Response.notFound("El producto con nombre: \"" + nombre + "\" no encontrado");
    }

    @RequestMapping(value = "/{nombre}/talleresPertinentes", method = RequestMethod.GET)
    public ResponseEntity<Object> findTalleresAptosParaProducir(@PathVariable("nombre") String nombreProducto) {
        try {
            @SuppressWarnings("unused")
            Producto producto = producto_Service.findByNombre(nombreProducto);                
            List<Taller> someTalleresOrNUll = producto_Service.findTalleresAptosParaProducir(nombreProducto);
            return (someTalleresOrNUll != null)
                ? Response.ok(someTalleresOrNUll, "Talleres recuperados exitosamente")
                : Response.notFound("No existe un taller apto para realizar este prod");
        }
        catch (ResponseStatusException exception) {
            return Response.notFound(exception.getReason());
        }
    }

    // BORRAR / MODIFICAR ?
    @RequestMapping(value = "/{nombre}/tallerSeleccionado", method = RequestMethod.GET)
    public ResponseEntity<Object> selectTallerParaFabricarProducto(@PathVariable("nombre") String nombreProducto) {
        try {
            @SuppressWarnings("unused")
            Producto producto = producto_Service.findByNombre(nombreProducto);                
            List<Taller> someTalleresOrNUll = producto_Service.findTalleresAptosParaProducir(nombreProducto);
            return (someTalleresOrNUll != null)
                ? Response.ok(someTalleresOrNUll.get(0).getCodigo(), "Taller recuperado exitosamente")
                : Response.notFound("No existe un taller apto para realizar este prod");
        }
        catch (ResponseStatusException exception) {
            return Response.notFound(exception.getReason());
        }
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Object> create(@RequestBody Producto newProducto) {
        if (newProducto.getId() != 0) {
            return Response.error(newProducto,
                "Los id no deben estar definidos, estos se generan de forma automatica");
        }
        return Response.ok(producto_Service.save(newProducto),
            "Producto " + newProducto.getNombre() + " ingresado correctamente");
    }

    @RequestMapping(method = RequestMethod.PUT)
    public ResponseEntity<Object> update(@RequestBody Producto updatedProducto) {
        if (updatedProducto.getId() <= 0) {
            return Response.error(updatedProducto,
                "El producto que desea actualizar no pudo ser encontrado");
        }
        return Response.ok(producto_Service.save(updatedProducto),
            "Producto " + updatedProducto.getNombre() + " actualizado correctamente");
    }
}
