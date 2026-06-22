package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorService {

    @Inject
    private ActorRepository actorRepository;

    public void guardar(Actor actor) {

        this.actorRepository.crear(actor);
    }

    public List<Actor> seleccionarPorIdActors(Integer id) {

        return this.actorRepository.seleccionarPorId(id);

    }

}
