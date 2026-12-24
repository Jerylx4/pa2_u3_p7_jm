package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    void create(Pedido pedido);
    Pedido read(Integer id);
    void update(Pedido pedido);
    void delete(Integer id);

}
