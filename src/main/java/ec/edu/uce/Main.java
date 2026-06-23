package ec.edu.uce;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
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

       private TransferenciaService transferenciaService;

       @Inject

       private CuentaBancariaService cuentaBancariaService;



        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

         
            CuentaBancaria cu1 = new CuentaBancaria();
            cu1.setNumeroCuenta("1234");
            cu1.setSaldo(new BigDecimal(500));
            cuentaBancariaService.guardar(cu1);

            CuentaBancaria cu2 = new CuentaBancaria();
            cu2.setNumeroCuenta("5678");
            cu2.setSaldo(new BigDecimal(1000));
            cuentaBancariaService.guardar(cu2);

            Integer idOrigen = cu1.getId();
            Integer idDestino = cu2.getId();
            BigDecimal monto = new BigDecimal(200);

            transferenciaService.realizarTransferencia(cu1, cu2, monto);

            


            CuentaBancaria origen = cuentaBancariaService.buscarPorId(idOrigen);
            CuentaBancaria destino = cuentaBancariaService.buscarPorId(idDestino);

            System.out.println("Transferencia Realizada");
            System.out.println("Saldo de la cuenta de origen: " + origen.getSaldo());
            System.out.println("Saldo de la cuenta de destino: " + destino.getSaldo());     
            



            

            
      
            return 0;
        }

    }
}
