package ec.edu.uce.infraestructura.repository;

import java.util.List;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AlumnoRepositoryImpl implements AlumnoRepository {


    @Inject
    private EntityManager em;
    @Override
    public void crear(Alumno alumno) {
    this.em.persist(alumno);   
    
    }
    @Override
    public List<Alumno> seleccionarPorId(Integer id) {

         TypedQuery<Alumno> miquery = this.em.createQuery(
                "SELECT a FROM Alumno a WHERE a.id = :id",Alumno.class);
        miquery.setParameter("id", id);
        return miquery.getResultList();
        
    }

}
