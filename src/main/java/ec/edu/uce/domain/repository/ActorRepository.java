package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Actor;

public interface ActorRepository {

    public void crear (Actor actor);

    public List<Actor> seleccionarPorId(Integer id);

}
