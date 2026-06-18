package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    @ApplicationScoped
    public static class App implements QuarkusApplication {

        @Inject
        private PedidoService pedidoService;

        @Inject
        private ClienteService clienteService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            Cliente c1 = new Cliente();
            c1.setNombre("jaime");
            c1.setCedula("1723530984");
            
            Pedido p1 = new Pedido();
            p1.setFecha(LocalDate.now());
            p1.setTotal(20.00);
            p1.setCliente(c1);  

            Pedido p2 = new Pedido();
            p2.setFecha(LocalDate.now());
            p2.setTotal(30.00);
            p2.setCliente(c1);

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p2);
            pedidos.add(p1);
            
            c1.setPedidos(pedidos);

            this.clienteService.guardar(c1);






            return 0;
        }

    }
}
