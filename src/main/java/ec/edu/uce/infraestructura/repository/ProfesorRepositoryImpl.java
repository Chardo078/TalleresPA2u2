package ec.edu.uce.infraestructura.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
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

    @Override
    public List<Profesor> seleccionarPorMateria(String materia) {
        TypedQuery<Profesor> miquery = this.eManager.createQuery("SELECT p FROM Profesor p WHERE p.materia= :materia",
                Profesor.class);
        miquery.setParameter("materia", materia);
        return miquery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorTitulo(String titulo) {
        TypedQuery<Profesor> miquery = this.eManager.createQuery("SELECT p FROM Profesor p Where p.titulo = :titulo",
                Profesor.class);
        miquery.setParameter("titulo", titulo);
        return miquery.getResultList();

    }

    @Override
    public Profesor seleccionarPorTelefono(String telefono) {
        TypedQuery<Profesor> miquery = this.eManager.createQuery(
                "SELECT p FROM Profesor p WHERE p.telefono = :telefono",
                Profesor.class);
        miquery.setParameter("telefono", telefono);
        return miquery.getResultList().getFirst();
    }

    @Override
    public List<Profesor> seleccionarPorNombre(String nombre) {
        TypedQuery<Profesor> miquery = this.eManager.createNamedQuery("Profesor.buscarPorNombre", Profesor.class);
        miquery.setParameter("nombre", nombre);
        return miquery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorGenero(String genero) {
        TypedQuery<Profesor> miquery = this.eManager.createNamedQuery("Profesor.buscarPorGenero", Profesor.class);
        miquery.setParameter("genero", genero);
        return miquery.getResultList();

    }

    @Override
    public List<Profesor> listarTodos() {

        TypedQuery<Profesor> miquery = this.eManager.createNamedQuery("Profesor.listarTodos", Profesor.class);

        return miquery.getResultList();

    }

    @Override
    public List<Profesor> listarTodosNativo() {

        Query miquery = this.eManager.createNativeQuery("SELECT * FROM profesor ", Profesor.class);
        return miquery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorMateriaNativo(String materia) {
        Query miquery = this.eManager.createNativeQuery("SELECT * FROM profesor WHERE prof_materia = :materia",
                Profesor.class);
        miquery.setParameter("materia", materia);
        return miquery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorApellidoNativo(String apellido) {
        Query miquery = this.eManager.createNativeQuery("SELECT * FROM profesor WHERE prof_apellido = :apellido",
                Profesor.class);

        miquery.setParameter("apellido", apellido);
        return miquery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorTelefonoNativo(String telefono) {
        Query miquery = this.eManager.createNativeQuery("SELECT * FROM profesor WHERE prof_telefono = :telefono",
                Profesor.class);
        miquery.setParameter("telefono", telefono);
        return miquery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Profesor> miqueri = cb.createQuery(Profesor.class);
        Root<Profesor> root = miqueri.from(Profesor.class);
        Predicate pr1 = cb.equal(root.get("nombre"), nombre);
        miqueri.select(root).where(pr1);

        TypedQuery<Profesor> queri = this.eManager.createQuery(miqueri);
        return queri.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorGeneroCriteria(String genero) {

        CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Profesor> miqueri = cb.createQuery(Profesor.class);
        Root<Profesor> root = miqueri.from(Profesor.class);
        List<Predicate> condicion = new ArrayList<>();
        if (genero != null) {

            Predicate pr1 = cb.equal(root.get("genero"), genero);
            condicion.add(pr1);

        }

        TypedQuery<Profesor> queri = this.eManager.createQuery(miqueri);
        return queri.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorTituloCriteria(String titulo) {
        
             CriteriaBuilder cb = this.eManager.getCriteriaBuilder();
        CriteriaQuery<Profesor> miqueri = cb.createQuery(Profesor.class);
        Root<Profesor> root = miqueri.from(Profesor.class);
        Predicate pr1 = cb.equal(root.get("titulo"), titulo);
        miqueri.select(root).where(pr1);

        TypedQuery<Profesor> queri = this.eManager.createQuery(miqueri);
        return queri.getResultList();

    }
    }


