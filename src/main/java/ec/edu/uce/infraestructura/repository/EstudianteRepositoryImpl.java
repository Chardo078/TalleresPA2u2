package ec.edu.uce.infraestructura.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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

    // 1.1 Query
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

    // 1.2 NamedQuery
    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {

        Query miquery = this.eManager.createNamedQuery("Estudiante.buscarporGenero");
        miquery.setParameter("genero", genero);
        return (List<Estudiante>) miquery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> miquery = this.eManager.createNamedQuery("Estudiante.buscarporGenero",
                Estudiante.class);
        miquery.setParameter("genero", genero);
        return miquery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorFechaNacEstudiantes(LocalDate Inicio,
            LocalDate Fin) {
        TypedQuery<Estudiante> miquery = this.eManager.createNamedQuery("Estudiante.buscarporfechaNacimiento",
                Estudiante.class);
        miquery.setParameter("inicio", Inicio);
        miquery.setParameter("fin", Fin);
        return miquery.getResultList();

    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> miquery = this.eManager.createNamedQuery("Estudiante.count", Long.class);
        return miquery.getSingleResult();

    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
        Query miquery = this.eManager.createNativeQuery("SELECT * FROM estudiante",
                Estudiante.class);
        return miquery.getResultList();

    }

    // Criteria API Query

    @Override
    public List<Estudiante> seleccionarTodosCriteria() {
        CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Estudiante> miqueri = cb.createQuery(Estudiante.class);
        // FROM
        Root<Estudiante> root = miqueri.from(Estudiante.class);
        // WHERE
        miqueri.select(root);

        TypedQuery<Estudiante> query = this.eManager.createQuery(miqueri);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Estudiante> miquery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = miquery.from(Estudiante.class);
        Predicate pre1 = cb.equal(root.get("nombre"), nombre);
        miquery.select(root).where(pre1);

        TypedQuery<Estudiante> query = this.eManager.createQuery(miquery);
        return query.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Estudiante> miquery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = miquery.from(Estudiante.class);
        List<Predicate> condiciones = new ArrayList<>();
        if (nombre != null) {
            Predicate pre1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(pre1);
        }
        if (apellido != null) {
            Predicate pre2 = cb.equal(root.get("apellido"), apellido);
            condiciones.add(pre2);
        }
        miquery.select(root).where(condiciones);
        TypedQuery<Estudiante> query = this.eManager.createQuery(miquery);
        return query.getResultList();

    }

}
