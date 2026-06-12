package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Paciente;
import ec.edu.uce.domain.repository.PacienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PacienteService {

    @Inject
    private PacienteRepository paRepository;

public void guardar (Paciente paciente)
{

this.paRepository.crear(paciente);

}


}
