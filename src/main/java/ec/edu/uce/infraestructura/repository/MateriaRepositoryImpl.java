package ec.edu.uce.infraestructura.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class MateriaRepositoryImpl implements MateriaRepository {

@Inject
private EntityManager em;

@Override
public void crear(Materia materia) {
    this.em.persist(materia);
}

@Override
public Materia seleccionarPorId(Integer id) {
return this.em.find(Materia.class, id);    
}



}
