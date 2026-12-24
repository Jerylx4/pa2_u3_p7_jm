package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void create(Cliente cliente) {
        this.em.persist(cliente);
    }

    @Override
    public Cliente read(Integer id) {
        return this.em.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.em.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Cliente cliente = this.em.find(Cliente.class, id);
        if (cliente != null) {
            this.em.remove(cliente);
        }
    }

}
