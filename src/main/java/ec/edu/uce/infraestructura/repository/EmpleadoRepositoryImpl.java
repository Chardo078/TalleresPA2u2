package ec.edu.uce.infraestructura.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EmpleadoRepositoryImpl implements EmpleadoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Empleado empleado) {


        this.em.persist(empleado);
    }

}
