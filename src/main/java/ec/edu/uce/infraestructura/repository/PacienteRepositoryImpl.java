package ec.edu.uce.infraestructura.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Paciente;
import ec.edu.uce.domain.repository.PacienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PacienteRepositoryImpl implements PacienteRepository {


    @Inject
    private EntityManager em;

    @Override
    public void crear(Paciente paciente) {
       this.em.persist(paciente);

    }




}
