package ec.edu.uce.infraestructura.repository;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {
    @Inject
    private EntityManager eManager;

    @Override
    
    public void crear(Estudiante estudiante) {
        this.eManager.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        return this.eManager.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.eManager.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        this.eManager.remove(this.seleccionarPorId(id));
    }

}
