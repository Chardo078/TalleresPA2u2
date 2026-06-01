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

            /*
             * Estudiante e1 = new Estudiante();
             * e1.setNombre("Jairo");
             * e1.setApellido("Pinto");
             * e1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * e1.setGenero("M");
             * this.eService.guardar(e1);
             * 
             * 
             * 
             * 
             * // Estudiante estudiantePorGenero = (Estudiante)
             * // this.eService.buscarPorGenero("F");
             * List<Estudiante> estudiantesPorRangoFechas = this.eService
             * .buscarPorFechaNacEstudiantes(LocalDate.of(2000, 03, 21), LocalDate.of(2001,
             * 06, 25));
             * System.out.println("\nEstudiantes nacidos entre 2000 y 2001:");
             * for (Estudiante est : estudiantesPorRangoFechas) {
             * System.out.println(est);
             * }
             * 
             * Long totalEstudiantes = this.eService.contarEstudiantes();
             * System.out.println("\nTotal de estudiantes registrados: " +
             * totalEstudiantes);
             * 
             * List<Estudiante> estudiantesNative = this.eService.buscarTodosNative();
             * 
             * for (Estudiante est : estudiantesNative) {
             * System.out.println(est);
             * }
             * 
             * 
             * 
             * 
             * 
             * 
             */
            Profesor p1 = new Profesor();
            p1.setNombre("Johana");
            p1.setApellido("Cruz");
            p1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
            p1.setGenero("F");
            p1.setMateria("literatura");
            p1.setTelefono("1234567890");
            p1.setTitulo("Magister");
            this.pService.guardar(p1);

            List<Profesor> pNombre = this.pService.buscaPorNombre("Johana");

            for (Profesor pNom : pNombre) {

                System.out.println("Profesores Registrados con el nombre buscado : " + pNom.getNombre() + " "
                        + pNom.getApellido());
            }

            List<Profesor> pGenero = this.pService.buscarPorGenero("M");
            System.out.println("Los Profesores de Genero Masculino son:");
            for (Profesor pGen : pGenero) {
                System.out.println(
                        "- " + pGen.getNombre() + " " + pGen.getApellido());

            }
            List<Profesor> pTodos = this.pService.buscarTodos();
            System.out.println("Todos Los Registros: ");

            for (Profesor pTod : pTodos) {
                System.out.println(pTod);
            }

            List<Profesor> pTodosNativo = this.pService.buscarTodosNativo();
            System.out.println("Listar Todos QueryNativo");
            for (Profesor pTodosN : pTodosNativo) {
                System.out.println(pTodosN);
            }
            List<Profesor> pMateriaNativo = this.pService.buscarPorMateriaNativo("matematicas");
            System.out.println("Profesores con materia de matematicas (Nativo):");
            for (Profesor pMateriaN : pMateriaNativo) {
                System.out.println("- " + pMateriaN.getNombre() + " " + pMateriaN.getApellido());
            }

            List<Profesor> pApellidoNativo = this.pService.buscarPorApellidoNativo("Cruz");
            System.out.println("Profesores con apellido buscado (Nativo):");
            for (Profesor pApellidoN : pApellidoNativo) {
                System.out.println("- " + pApellidoN.getNombre() + " " + pApellidoN.getApellido());
            }

            List<Profesor> pTelefonoNativo = this.pService.buscarPorTelefonoNativo("0987654321");
            System.out.println("PROFESORES CON EL TELEFONO BUSCADO (nativo):");
            for (Profesor pTelefonoN : pTelefonoNativo) {
                System.out.println("- " + pTelefonoN.getNombre() + " " + pTelefonoN.getApellido());
            }
            return 0;
        }
    }
}
