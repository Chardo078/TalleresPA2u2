package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Pelicula;

public interface PeliculaRepository {

    public void crear(Pelicula pelicula);

    public List<Pelicula> seleccionarPorId(Integer id);

}
