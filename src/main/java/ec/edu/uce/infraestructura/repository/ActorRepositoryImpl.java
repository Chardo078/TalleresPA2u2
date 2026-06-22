package ec.edu.uce.infraestructura.repository;

import java.util.List;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Pelicula;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ActorRepositoryImpl implements ActorRepository{

    
    @Inject

    private EntityManager em;

    @Override
    public void crear(Actor actor) {

        this.em.persist(actor);
    }

    @Override
    public List<Actor> seleccionarPorId(Integer id) {

        TypedQuery<Actor> query = this.em.createQuery(
                "SELECT a FROM Actor a JOIN a.peliculas  WHERE a.id = :id",
                Actor.class);
        query.setParameter("id", id);
        return query.getResultList();
    }

}


