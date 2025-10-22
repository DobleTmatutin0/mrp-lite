package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.ArrayList;

import unpsjb.labprog.backend.model.Producto;
import unpsjb.labprog.backend.model.Taller;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service

public class Producto_Service {
    
    @Autowired
    Producto_Repository producto_Repository;

    public List<Producto> findAll() {
        List<Producto> result = new ArrayList<>();
        producto_Repository.findAll().forEach(producto -> result.add(producto));
        return result;
    }

    public Producto findByNombre(String nombre) {
        return producto_Repository.findByNombre(nombre)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
            "El producto no existe"));
    }

    public List<Taller> findTalleresAptosParaProducir(String nombreProducto) {
        List<Taller> result = new ArrayList<>();
        result = producto_Repository.findTalleresAptosParaRealizarUnProducto(nombreProducto).get();
        return result;
    }

    @Transactional
    public Producto save(Producto newProducto) {
        return producto_Repository.save(newProducto);
    }
}
