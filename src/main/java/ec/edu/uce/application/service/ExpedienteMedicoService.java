package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.ExpedienteMedico;
import ec.edu.uce.domain.model.Paciente;
import ec.edu.uce.domain.repository.ExpedienteMedicoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped

public class ExpedienteMedicoService {

    @Inject
    private ExpedienteMedicoRepository expedienteMedicoRepository;

    @Transactional
    public void guardar(ExpedienteMedico expedienteMedico) {
        Paciente pa1 = new Paciente();

        this.expedienteMedicoRepository.crear(expedienteMedico);

    }
}
