package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService eService;
        @Inject
        private ProfesorService pService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            Estudiante e1 = new Estudiante();
            e1.setNombre("Jairo");
            e1.setApellido("Pinto");
            e1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
            e1.setGenero("M");
            this.eService.guardar(e1);

            /*
             * 
             * this.eService.buscar(2);
             * 
             * if (e1 != null) {
             * System.out.println("Estudiante encontrado con éxito:");
             * System.out.println("Nombre: " + e1.getNombre());
             * System.out.println("Apellido: " + e1.getApellido());
             * System.out.println("Género: " + e1.getGenero());
             * } else {
             * System.out.println("No se encontró ningún estudiante ");
             * 
             * }
             * 
             * if (e1 != null) {
             * 
             * e1.setApellido(" suarez");
             * 
             * this.eService.actualizar(e1);
             * System.out.println("estudiante actualizado");
             * 
             * } else { }
             * this.eService.eliminar(2);
             * System.out.println("ESTUDIANTE ELIMINADO");
             * 
             * List<Estudiante> estudiantes = this.eService.buscarTodos(null);
             * System.out.println("Lista de estudiantes:");
             * for (Estudiante est : estudiantes) {
             * System.out.println("- " + est.getNombre() + " " + est.getApellido());
             * }
             * 
             * List<Estudiante> estudiantesPorNombre =
             * this.eService.buscarPorNombre("jose");
             * System.out.println("Estudiantes con el nombre 'jose':");
             * for (Estudiante est : estudiantesPorNombre) {
             * System.out.println("- " + est.getNombre() + " " + est.getApellido());
             * }
             * 
             * Estudiante estudiantePorCedula = this.eService.buscarPorCedula("1234567890");
             * if (estudiantePorCedula != null) {
             * System.out.println("Estudiante encontrado con cédula '1234567890':");
             * System.out.println("- " + estudiantePorCedula.getNombre() + " " +
             * estudiantePorCedula.getApellido());
             * } else {
             * System.out.
             * println("No se encontró ningún estudiante con la cédula '1234567890'");
             * }
             * 
             * 
             * 
             */
            // Estudiante estudiantePorGenero = (Estudiante)
            // this.eService.buscarPorGenero("F");
            List<Estudiante> estudiantesPorRangoFechas = this.eService
                    .buscarPorFechaNacEstudiantes(LocalDate.of(2000, 03, 21), LocalDate.of(2001, 06, 25));
            System.out.println("\nEstudiantes nacidos entre 2000 y 2001:");
            for (Estudiante est : estudiantesPorRangoFechas) {
                System.out.println(est);
            }

            Long totalEstudiantes = this.eService.contarEstudiantes();
            System.out.println("\nTotal de estudiantes registrados: " + totalEstudiantes);

            List<Estudiante> estudiantesNative = this.eService.buscarTodosNative();
         
            for (Estudiante est : estudiantesNative) {
                System.out.println(est);
            }

            // ------------------------------------------------//
            /*
             * Profesor p1 = new Profesor();
             * p1.setNombre("Jonas");
             * p1.setApellido("cruz");
             * p1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * p1.setGenero("M");
             * p1.setMateria("literatura");
             * p1.setTelefono("1234567890");
             * p1.setTitulo("Magister");
             * this.pService.guardar(p1);
             * 
             * List<Profesor> profesorPorMateria =
             * this.pService.buscarPorMateria("matematicas");
             * 
             * System.out.println("PROFESORES DE MATEMATICAS");
             * for (Profesor prof: profesorPorMateria)
             * {
             * System.out.println("-"+prof.getNombre()+" "+prof.getApellido());
             * 
             * }
             * 
             * List<Profesor> profesorPorTitulo =this.pService.buscarPorTitulo("Ingeniero");
             * 
             * System.out.println("PROFESORES CON TITULO DE INGENIERIA");
             * 
             * for (Profesor prof: profesorPorTitulo){
             * 
             * System.out.println("-"+prof.getNombre()+" "+prof.getApellido());
             * }
             * 
             * 
             * Profesor profesorPorTelefono = this.pService.buscarPorTelefono("1234567890");
             * if (profesorPorTelefono != null) {
             * System.out.println("Profesor encontrado con telefono '1234567890':");
             * System.out.println("- " +profesorPorTelefono.getNombre() + " "
             * +profesorPorTelefono.getApellido() );
             * } else {
             * System.out.println("No se encontró ningún profesor con telefono '1234567890'"
             * );
             * }
             * 
             * /*this.pService.buscar(1);
             * 
             * if (p1 != null) {
             * System.out.println("Profesor encontrado con éxito:");
             * System.out.println("Nombre: " + p1.getNombre());
             * System.out.println("Apellido: " + p1.getApellido());
             * System.out.println("Género: " + p1.getGenero());
             * } else {}
             * 
             * 
             * if (p1 != null) {
             * 
             * p1.setApellido(" suarez");
             * 
             * this.pService.actualizar(p1);
             * System.out.println("profesor actualizado");
             * 
             * } else {}
             * 
             * 
             * this.pService.eliminar(2);
             * System.out.println("Profesor ELIMINADO");
             */

            return 0;
        }
    }
}
