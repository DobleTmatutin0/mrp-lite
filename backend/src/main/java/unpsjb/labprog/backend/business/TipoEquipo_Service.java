package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.ArrayList;

import unpsjb.labprog.backend.model.TipoEquipo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class TipoEquipo_Service {
    
    @Autowired

    TipoEquipo_Repository tipoEquipo_Repository;

    public List<TipoEquipo> findAll() {
        List<TipoEquipo> result = new ArrayList<>();
        tipoEquipo_Repository.findAll().forEach(tipoEquipo -> result.add(tipoEquipo));
        return result;
    }


    public TipoEquipo findByCode(String code) {
        return tipoEquipo_Repository.findByCode(code).orElse(null);
    }

    public List<TipoEquipo> search(String nombreTipoEquipo) {
        return tipoEquipo_Repository.search("%" + nombreTipoEquipo.toUpperCase() + "%");
    }

    @Transactional
    public TipoEquipo save(TipoEquipo newTipoEquipo) {
        return tipoEquipo_Repository.save(newTipoEquipo);
    }

    @Transactional
    public void delete(String nombre) {
        tipoEquipo_Repository.findByCode(nombre)
            .ifPresent(tipoEquipo_Repository::delete);
    }
}
