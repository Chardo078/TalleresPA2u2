package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ActorService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.PeliculaService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Pelicula;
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
        private PeliculaService peliculaService;

        @Inject
        private ActorService actorService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            Actor a1 = new Actor();
            a1.setNombre("Samuel");

            Pelicula p1 = new Pelicula();

            p1.setTitulo("Movie1");

            Pelicula p2 = new Pelicula();

            p2.setTitulo("Movie2");

            List<Pelicula> listPeliculas = List.of(p1, p2);

            a1.setPeliculas(listPeliculas);

            this.actorService.guardar(a1);

            List<Actor> selecPorId = this.actorService.seleccionarPorIdActors(1);

            System.out.println("Peliculas del actor con id 1");

            for (Actor act : selecPorId) {

                for (Pelicula peli : act.getPeliculas()) {

                    System.out.println("- " + peli.getTitulo());
                }
            }

            return 0;
        }

    }
}
