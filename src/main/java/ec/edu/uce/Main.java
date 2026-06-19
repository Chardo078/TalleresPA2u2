package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AutorService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.LibroService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Libro;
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
        private AutorService autorService;

        @Inject
        private LibroService libroService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            Autor a1 = new Autor();
            a1.setNombre("jaime");

            Libro l1 = new Libro();
            l1.setTitulo("libro1a");
            l1.setAutor(a1);

            Libro l2 = new Libro();
            l2.setTitulo("libro2a");
            l2.setAutor(a1);

            List<Libro> libro = new ArrayList<>();
            libro.add(l1);
            libro.add(l2);
            a1.setLibro(libro);

            this.autorService.guardar(a1);

            return 0;
        }

    }
}
