package unpsjb.labprog.backend.business;

import java.util.List;
import java.util.ArrayList;

import unpsjb.labprog.backend.model.Taller;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Service

public class Taller_Service {
    
    @Autowired

    Taller_Repository taller_Repository;

    public List<Taller> findAll() {
        List<Taller> result = new ArrayList<>();
        taller_Repository.findAll().forEach(taller -> result.add(taller));
        return result;
    }
    
    public Taller findByCode(String code) {
        return taller_Repository.findByCode(code).orElse(null);
    }

    @Transactional
    public Taller save(Taller newTaller) {
        return taller_Repository.save(newTaller);
    }

    @Transactional
    public void delete(String codigo) {
        taller_Repository.findByCode(codigo)
            .ifPresent(taller_Repository::delete);
    }
}
