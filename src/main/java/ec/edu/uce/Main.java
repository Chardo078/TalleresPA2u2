package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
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
        private PedidoService pedidoService;

        @Inject
        private ClienteService clienteService;

        @Inject
        private MateriaService materiaService;

        @Inject
        private AlumnoService alumnoService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            /*
             * // Alumno que tomo 2 materias
             * Alumno a1 = new Alumno();
             * a1.setNombre("david");
             * 
             * Materia m1 = new Materia();
             * 
             * m1.setNombre("avanzada");
             * m1.setCreditos(4);
             * 
             * 
             * Materia m2 = new Materia();
             * 
             * m2.setNombre("web");
             * m2.setCreditos(6);
             * 
             * List<Materia> listMaterias = List.of(m1,m2);
             * 
             * 
             * a1.setMaterias(listMaterias);
             * 
             * this.alumnoService.guardar(a1);
             * 
             */

            Materia m3 = new Materia();

            m3.setNombre("distribuida");
            m3.setCreditos(8);

            Alumno a2 = new Alumno();
            a2.setNombre("Raul");
            a2.setMaterias(List.of(m3));

            Alumno a3 = new Alumno();
            a3.setNombre("Enner");

            a3.setMaterias(List.of(m3));

            m3.setAlumnos(List.of(a2, a3));

            this.materiaService.guardar(m3);

            
            List<Alumno> alumnPorMateria = this.alumnoService.alumnosPorMateria(1);


            System.out.println("aLUMNOS POR MATERIA");

            for(Alumno aMat:alumnPorMateria)
            {
                System.out.println(aMat);
            }
            
            return 0;
        }

    }
}
