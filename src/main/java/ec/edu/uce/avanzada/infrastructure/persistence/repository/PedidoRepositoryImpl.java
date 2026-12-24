package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void create(Pedido pedido) {
        this.em.persist(pedido);
    }

    @Override
    public Pedido read(Integer id) {
        return this.em.find(Pedido.class, id);
    }

    @Override
    public void update(Pedido pedido) {
        this.em.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Pedido pedido = this.em.find(Pedido.class, id);
        if (pedido != null) {
            this.em.remove(pedido);
        }
    }

}
