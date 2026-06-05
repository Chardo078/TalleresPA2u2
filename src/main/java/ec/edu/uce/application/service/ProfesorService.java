package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.crear(profesor);

    }

    public void buscar(Integer id) {
        this.profesorRepository.seleccionarPorId(id);

    }

    public void actualizar(Profesor profesor) {
        this.profesorRepository.actualizar(profesor);

    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminar(id);
    }

    public List<Profesor> buscarPorMateria(String materia) {

        return this.profesorRepository.seleccionarPorMateria(materia);

    }

    public List<Profesor> buscarPorTitulo(String titulo) {
        return this.profesorRepository.seleccionarPorTitulo(titulo);

    }

    public Profesor buscarPorTelefono(String telefono) {

        return this.profesorRepository.seleccionarPorTelefono(telefono);
    }

    public List<Profesor> buscaPorNombre(String nombre){

        return this.profesorRepository.seleccionarPorNombre(nombre);

    }

    public List<Profesor> buscarPorGenero(String genero){

        return this.profesorRepository.seleccionarPorGenero(genero);
    }

    public List<Profesor> buscarTodos(){

        return this.profesorRepository.listarTodos();
    }

    public List<Profesor> buscarTodosNativo(){

        return this.profesorRepository.listarTodosNativo();
    }

    public List<Profesor> buscarPorMateriaNativo(String materia)
    {
        return this.profesorRepository.seleccionarPorMateriaNativo(materia);
    }

     public List<Profesor> buscarPorApellidoNativo(String apellido)
    {
        return this.profesorRepository.seleccionarPorApellidoNativo(apellido);
    }

     public List<Profesor> buscarPorTelefonoNativo(String telefono)
    {
        return this.profesorRepository.seleccionarPorTelefonoNativo(telefono);
    }

    public List<Profesor> seleccionarPorNombreCriteria(String nombre) { 
        return  this.profesorRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Profesor> seleccionarPorGeneroCriteria(String genero) {
        return this.profesorRepository.seleccionarPorGeneroCriteria(genero);
     }

    public List<Profesor> seleccionarPorTituloCriteria(String titulo) { 

        return this.profesorRepository.seleccionarPorTituloCriteria(titulo);
    }
    


}
