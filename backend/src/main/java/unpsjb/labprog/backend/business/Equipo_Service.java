package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.ArrayList;

import unpsjb.labprog.backend.model.Equipo;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Service

public class Equipo_Service {
    
    @Autowired

    Equipo_Repository equipo_Repository;

    public List<Equipo> findAll() {
        List<Equipo> result = new ArrayList<>();
        equipo_Repository.findAll().forEach(equipo -> result.add(equipo));
        return result;
    }

    @Transactional
    public Equipo save(Equipo newEquipo) {
        return equipo_Repository.save(newEquipo);
    }
}
