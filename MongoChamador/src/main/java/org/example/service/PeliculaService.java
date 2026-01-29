package org.example.service;

import org.example.models.Pelicula;
import org.example.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {
    private final PeliculaRepository repository;
    @Autowired
    public PeliculaService(PeliculaRepository repository) {
        this.repository = repository;
    }
    public void crearPelicula(Pelicula pelicula) {
        repository.save(pelicula);
    }
    public void eliminarPelicula(String id) {
        repository.deleteById(id);
    }
    public List<Pelicula> obtenerTodasPeliculas() {
        return repository.findAll();
    }
}
