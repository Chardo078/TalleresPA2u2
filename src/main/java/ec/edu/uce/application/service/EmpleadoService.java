package ec.edu.uce.application.service;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped

public class EmpleadoService {

    @Inject 
    
    private EmpleadoRepository empleadoRepository;

    @Transactional
    public void guardar(Empleado empleado) {


         Ciudadano ciu1 = new Ciudadano();
           // ciu1.setNombre("Juan");
            //ciu1.setApellido("Perez");
            //ciu1.setFechaNacimiento(LocalDateTime.now());
            //ciu1.setNombre("Jose");
            //empleado.setCiudadano(ciu1);

        this.empleadoRepository.crear(empleado);
    }

}
