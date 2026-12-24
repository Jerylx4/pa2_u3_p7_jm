package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class App implements QuarkusApplication{

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        // Ejemplo de Cliente y Pedido
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Perez");
        cliente.setCedula("1712345678");
        this.clienteService.registrar(cliente);

        Pedido pedido1 = new Pedido();
        pedido1.setFecha(LocalDate.now());
        pedido1.setNumero("PED-001");
        pedido1.setCliente(cliente);
        this.pedidoService.registrar(pedido1);


        Pedido pedido2 = new Pedido();
        pedido2.setFecha(LocalDate.now());
        pedido2.setNumero("PED-002");
        pedido2.setCliente(cliente);
        this.pedidoService.registrar(pedido2);

        Pedido pedido3 = new Pedido();
        pedido3.setFecha(LocalDate.now());
        pedido3.setNumero("PED-003");
        pedido3.setCliente(cliente);
        this.pedidoService.registrar(pedido3);

        System.out.println(this.clienteService.buscarPorId(cliente.getId()));
        System.out.println(this.pedidoService.buscarPorId(pedido2.getId()));
        System.out.println(this.pedidoService.buscarPorId(pedido3.getId()));

        return 0;
    }

    
}
