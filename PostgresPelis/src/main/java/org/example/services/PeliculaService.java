package org.example.services;

import org.example.models.Pelicula;
import org.example.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class PeliculaService {
    private final PeliculaRepository peliculaRepository;
    @Autowired
    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }
    public Optional<Pelicula> obtenerPeliculaPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    public Optional<Pelicula> guardarPelicula(Pelicula pelicula) {
        Pelicula peliculaGuardada = peliculaRepository.save(pelicula);
        return Optional.of(peliculaGuardada);
    }

    public Optional<Pelicula> eliminarPelicula(Long id) {
        Optional<Pelicula> peliculaEliminar = peliculaRepository.findById(id);
        peliculaEliminar.ifPresent(peliculaRepository::delete);
        return peliculaEliminar;
    }

    public Optional<Pelicula> eliminarPelicula(Pelicula pelicula) {
        Optional<Pelicula> peliculaEliminar = peliculaRepository.findById(pelicula.getIdPelicula());
        peliculaEliminar.ifPresent(peliculaRepository::delete);
        return peliculaEliminar;
    }
    public Optional<List<Pelicula>> obtenerTodasPeliculas() {
        List<Pelicula> peliculas = peliculaRepository.findAll();
        return Optional.of(peliculas);
    }
    public Optional<Pelicula> obtenerPeliculaPorTitulo(String titulo) {
        return peliculaRepository.findByTitulo(titulo);
    }

}
