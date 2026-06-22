package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Pelicula;
import ec.edu.uce.domain.repository.ActorRepository;
import ec.edu.uce.domain.repository.PeliculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PeliculaService {


        @Inject
    private PeliculaRepository peliculaRepository;

    public void guardar(Pelicula pelicula) {

        this.peliculaRepository.crear(pelicula);

    }

    public List<Pelicula> seleccionarPorIdPeliculas(Integer id) {

        return this.peliculaRepository.seleccionarPorId(id);

    }

}


