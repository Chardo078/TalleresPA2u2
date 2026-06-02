package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {

        this.estudianteRepository.crear(estudiante);
    }

    public void actualizar(Estudiante estudiante) {

        this.estudianteRepository.actualizar(estudiante);

    }

    public Estudiante buscar(Integer id) {

        return this.estudianteRepository.seleccionarPorId(id);

    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);

    }

    public List<Estudiante> buscarTodos(Estudiante estudiante) {
        return this.estudianteRepository.seleccionarTodos();
    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        return this.estudianteRepository.seleccionarPorNombre(nombre);
    }

    public Estudiante buscarPorCedula(String cedula) {
        return this.estudianteRepository.seleccionarPorCedula(cedula);

    }

    public List<Estudiante> buscarPorGenero(String genero) {
        return this.estudianteRepository.seleccionarPorGenero(genero);

    }

    public List<Estudiante> buscarPorGeneroTyped(String genero) {
        return this.estudianteRepository.seleccionarPorGeneroTyped(genero);

    }

    public List<Estudiante> buscarPorFechaNacEstudiantes(LocalDate Inicio, LocalDate Fin) {
        return this.estudianteRepository.seleccionarPorFechaNacEstudiantes(Inicio, Fin);

    }

    public Long contarEstudiantes() {
        return this.estudianteRepository.seleccionarContar();

    }

    public List<Estudiante> buscarTodosNative() {
        return this.estudianteRepository.seleccionarTodosNative();

    }

    public List<Estudiante> buscarTodosCriteria() {

        return this.estudianteRepository.seleccionarTodosCriteria();

    }

    public List<Estudiante> buscarPorNombreCriteria(String nombre){

        return this.estudianteRepository.seleccionarPorNombreCriteria(nombre);
        
    }

    public List<Estudiante> buscarDinamicoCriteria(String nombre, String apellido){

        return this.estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }



}