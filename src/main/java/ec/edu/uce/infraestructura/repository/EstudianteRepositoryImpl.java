package ec.edu.uce.infraestructura.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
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

    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> miquery = this.eManager.createQuery("SELECT e FROM Estudiante e",
                Estudiante.class);
        return miquery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {
        TypedQuery<Estudiante> miquery = this.eManager.createQuery(
                "SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        miquery.setParameter("nombre1", nombre);
        return miquery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        TypedQuery<Estudiante> miquery = this.eManager.createQuery(
                "SELECT e FROM Estudiante e WHERE e.cedula = :cedula",
                Estudiante.class);
        miquery.setParameter("cedula", cedula);
        // return miquery.getSingleResult();
       // return miquery.getResultList().getFirst();
    return miquery.getResultList().getLast();
    }

}
