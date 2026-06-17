package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ExpedienteMedicoService;
import ec.edu.uce.application.service.PacienteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.ExpedienteMedico;
import ec.edu.uce.domain.model.Paciente;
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
        private PacienteService paService;

        @Inject
        private ExpedienteMedicoService expedienteMedicoService;

        @Override

        public int run(String... args) {

            System.out.println("CONEXION A BASE DE DATOS");

            Paciente pa1 = new Paciente();
            pa1.setNombre("Byron");
            pa1.setEdad("26");
            this.paService.guardar(pa1);

            ExpedienteMedico exp1 = new ExpedienteMedico();
            exp1.setEstatura("178");
            exp1.setPesoKg("64");
            this.expedienteMedicoService.guardar(exp1);
            return 0;
        }

    }
}
