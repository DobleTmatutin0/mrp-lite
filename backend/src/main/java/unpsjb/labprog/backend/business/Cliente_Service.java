package unpsjb.labprog.backend.business;

import java.util.ArrayList;
import java.util.List;

import unpsjb.labprog.backend.model.Cliente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class Cliente_Service {

    @Autowired

    Cliente_Repository cliente_Repository;

    public List<Cliente> findAll() {
        List<Cliente> result = new ArrayList<>();
        cliente_Repository.findAll().forEach(cliente -> result.add(cliente));
        return result;
    }

    public Cliente findByCuit(long cuit) {
        return cliente_Repository.findByCuit(cuit).orElse(null);
    }

    @Transactional
    public Cliente save(Cliente newCliente) {
        return cliente_Repository.save(newCliente);
    }

    @Transactional
    public void delete(long cuit) {
        cliente_Repository.findByCuit(cuit)
            .ifPresent(cliente_Repository::delete);
    }
}
