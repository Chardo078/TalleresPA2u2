package ec.edu.uce.infraestructura.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.ExpedienteMedico;
import ec.edu.uce.domain.repository.ExpedienteMedicoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ExpedienteMedicoRepositoryImpl implements ExpedienteMedicoRepository {

    @Inject
    private EntityManager em;
    @Override
    public void crear(ExpedienteMedico expedienteMedico) {
      this.em.persist(expedienteMedico);
    }



}
