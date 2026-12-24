package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {

    void create(Cliente cliente);
    Cliente read(Integer id);
    void update(Cliente cliente);
    void delete(Integer id);

}
