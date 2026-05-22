package ec.edu.uce;

import java.time.LocalDate;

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

            this.eService.buscar(2);

            if (e1 != null) {
                System.out.println("Estudiante encontrado con éxito:");
                System.out.println("Nombre: " + e1.getNombre());
                System.out.println("Apellido: " + e1.getApellido());
                System.out.println("Género: " + e1.getGenero());
            } else {
                System.out.println("No se encontró ningún estudiante ");

            }

            if (e1 != null) {

                e1.setApellido(" suarez");

                this.eService.actualizar(e1);
                System.out.println("estudiante actualizado");

            } else {
                System.out.println("No se encontró ningún estudiante ");

            }
            this.eService.eliminar(2);
            System.out.println("ESTUDIANTE ELIMINADO");

            //------------------------------------------------//
             Profesor p1 = new Profesor();
            p1.setNombre("Jonas");
            p1.setApellido("cruz");
            p1.setFechaNacimiento(LocalDate.of(1998, 6, 15));
            p1.setGenero("M");
            this.pService.guardar(p1);

            this.pService.buscar(1);

            if (p1 != null) {
                System.out.println("Profesor encontrado con éxito:");
                System.out.println("Nombre: " + p1.getNombre());
                System.out.println("Apellido: " + p1.getApellido());
                System.out.println("Género: " + p1.getGenero());
            } else {}
            

            if (p1 != null) {

                p1.setApellido(" suarez");

                this.pService.actualizar(p1);
                System.out.println("profesor actualizado");

            } else {}
                
            
            this.pService.eliminar(2);
            System.out.println("Profesor ELIMINADO");

            return 0;
        }
    }
}
