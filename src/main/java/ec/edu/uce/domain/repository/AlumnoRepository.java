package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Alumno;

public interface AlumnoRepository {

    public void crear (Alumno alumno);

    public List<Alumno> seleccionarPorId (Integer id);

}
