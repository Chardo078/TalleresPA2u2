package ec.edu.uce.infraestructura.repository;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager eManager;

    @Override
    public void crear(Profesor profesor) {
        this.eManager.persist(profesor);

    }

    @Override
    public Profesor seleccionarPorId(Integer id) {

        return this.eManager.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.eManager.merge(profesor);

    }

    @Override
    public void eliminar(Integer id) {

        this.eManager.remove(this.seleccionarPorId(id));

    }

}
