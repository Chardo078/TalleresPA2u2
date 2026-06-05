package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);

    public Profesor seleccionarPorId(Integer id);

    public void actualizar(Profesor profesor);

    public void eliminar(Integer id);

    public List<Profesor> seleccionarPorMateria(String materia);

    public List<Profesor> seleccionarPorTitulo(String titulo);

    public Profesor seleccionarPorTelefono(String telefono);

    public List<Profesor> seleccionarPorNombre(String nombre);

    public List<Profesor> seleccionarPorGenero(String genero);

    public List<Profesor> listarTodos();

    public List<Profesor> listarTodosNativo();

    public List<Profesor> seleccionarPorMateriaNativo(String materia);

    public List<Profesor> seleccionarPorApellidoNativo(String apellido);

    public List<Profesor> seleccionarPorTelefonoNativo(String telefono);

    public List<Profesor> seleccionarPorNombreCriteria(String nombre);

    public List<Profesor> seleccionarPorGeneroCriteria(String genero);

    public List<Profesor> seleccionarPorTituloCriteria(String titulo);

    

}
