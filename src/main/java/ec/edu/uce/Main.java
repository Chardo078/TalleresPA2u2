package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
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
             * e1.setNombre(null);
             * e1.setApellido(null);
             * e1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * e1.setGenero("M");
             * this.eService.guardar(e1);
             * 
             * Estudiante e2 = new Estudiante();
             * e2.setNombre(null);
             * e2.setApellido("Pila");
             * e2.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * e2.setGenero("M");
             * this.eService.guardar(e2);
             * 
             * Estudiante e3 = new Estudiante();
             * e3.setNombre("Jair");
             * e3.setApellido(null);
             * e3.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * e3.setGenero("M");
             * this.eService.guardar(e3);
             * 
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
             * 
             * Profesor p1 = new Profesor();
             * p1.setNombre("Johana");
             * p1.setApellido("Cruz");
             * p1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
             * p1.setGenero("F");
             * p1.setMateria("literatura");
             * p1.setTelefono("1234567890");
             * p1.setTitulo("Magister");
             * this.pService.guardar(p1);
             * 
             * List<Profesor> pNombre = this.pService.buscaPorNombre("Johana");
             * 
             * for (Profesor pNom : pNombre) {
             * 
             * System.out.println("Profesores Registrados con el nombre buscado : " +
             * pNom.getNombre() + " "
             * + pNom.getApellido());
             * }
             * 
             * List<Profesor> pGenero = this.pService.buscarPorGenero("M");
             * System.out.println("Los Profesores de Genero Masculino son:");
             * for (Profesor pGen : pGenero) {
             * System.out.println(
             * "- " + pGen.getNombre() + " " + pGen.getApellido());
             * 
             * }
             * List<Profesor> pTodos = this.pService.buscarTodos();
             * System.out.println("Todos Los Registros: ");
             * 
             * for (Profesor pTod : pTodos) {
             * System.out.println(pTod);
             * }
             * 
             * List<Profesor> pTodosNativo = this.pService.buscarTodosNativo();
             * System.out.println("Listar Todos QueryNativo");
             * for (Profesor pTodosN : pTodosNativo) {
             * System.out.println(pTodosN);
             * }
             * List<Profesor> pMateriaNativo =
             * this.pService.buscarPorMateriaNativo("matematicas");
             * System.out.println("Profesores con materia de matematicas (Nativo):");
             * for (Profesor pMateriaN : pMateriaNativo) {
             * System.out.println("- " + pMateriaN.getNombre() + " " +
             * pMateriaN.getApellido());
             * }
             * 
             * List<Profesor> pApellidoNativo =
             * this.pService.buscarPorApellidoNativo("Cruz");
             * System.out.println("Profesores con apellido buscado (Nativo):");
             * for (Profesor pApellidoN : pApellidoNativo) {
             * System.out.println("- " + pApellidoN.getNombre() + " " +
             * pApellidoN.getApellido());
             * }
             * 
             * List<Profesor> pTelefonoNativo =
             * this.pService.buscarPorTelefonoNativo("0987654321");
             * System.out.println("PROFESORES CON EL TELEFONO BUSCADO (nativo):");
             * for (Profesor pTelefonoN : pTelefonoNativo) {
             * System.out.println("- " + pTelefonoN.getNombre() + " " +
             * pTelefonoN.getApellido());
             * }
             * 
             * 
             * List<Estudiante> eTodosCriteria = this.eService.buscarTodosCriteria();
             * 
             * System.out.println("Todos los registros(Criteria API)");
             * 
             * for (Estudiante eTodosC : eTodosCriteria) {
             * 
             * System.out.println(eTodosC);
             * }
             * 
             * List<Estudiante> eNombreCriteria =
             * this.eService.buscarPorNombreCriteria("Jairo");
             * 
             * System.out.println("Estudiantes con el nombre buscado(Criteria API)");
             * 
             * for (Estudiante eNombreC : eNombreCriteria) {
             * 
             * System.out.println(eNombreC);
             * }
             * 
             * List<Estudiante> eDinamicoCriteria =
             * this.eService.buscarDinamicoCriteria("Jair", null);
             * 
             * System.out.println("Estudiantes con el nombre y apellido nulo(Criteria API)"
             * );
             * 
             * for (Estudiante eDinamicoC : eDinamicoCriteria) {
             * 
             * System.out.println(eDinamicoC);
             * 
             * }
             * 
             * List<Estudiante> eDinamicoCriteria1 =
             * this.eService.buscarDinamicoCriteria(null, null);
             * 
             * System.out.
             * println("Estudiantes con el nombre nulo y apellido nulo(Criteria API)");
             * 
             * for (Estudiante eDinamicoC1 : eDinamicoCriteria1) {
             * 
             * System.out.println(eDinamicoC1);
             * 
             * }
             * 
             * List<Estudiante> eDinamicoCriteria2 =
             * this.eService.buscarDinamicoCriteria(null, "Pila");
             * 
             * System.out.
             * println("Estudiantes con el nombre nulo y apellido nulo(Criteria API)");
             * 
             * for (Estudiante eDinamicoC2 : eDinamicoCriteria2) {
             * 
             * System.out.println(eDinamicoC2);
             * 
             * }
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

            List<Profesor> eNombreCriteria = this.pService.seleccionarPorNombreCriteria("Johana");
            System.out.println("Nombre Buscado Criteria");

            for (Profesor pro : eNombreCriteria) {
                System.out.println(pro);
            }

            List<Profesor> eGeneroCriteria = this.pService.seleccionarPorGeneroCriteria("F");
            System.out.println("Genero Buscado Criteria");

            for (Profesor pro : eGeneroCriteria) {
                System.out.println(pro);
            }

            List<Profesor> eTituloCriteria = this.pService.seleccionarPorTituloCriteria("Magister");
            System.out.println("Titulo buscado Criteria");

            for (Profesor pro : eTituloCriteria) {
                System.out.println(pro);
            }

            return 0;
        }

    }
}
