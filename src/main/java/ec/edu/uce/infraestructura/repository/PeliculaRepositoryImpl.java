package ec.edu.uce.infraestructura.repository;

import java.util.List;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pelicula;
import ec.edu.uce.domain.repository.PeliculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class PeliculaRepositoryImpl implements PeliculaRepository {

    @Inject

    private EntityManager em;

    @Override
    public void crear(Pelicula pelicula) {

        this.em.persist(pelicula);
    }

    @Override
    public List<Pelicula> seleccionarPorId(Integer id) {
 


    TypedQuery<Pelicula> query = this.em.createQuery(
        "SELECT p FROM Pelicula p JOIN p.actores a WHERE p.id = :id", 
        Pelicula.class
    );
    query.setParameter("id", id);
    return query.getResultList();
}

    

}
