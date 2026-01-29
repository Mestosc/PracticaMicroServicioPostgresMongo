package org.example.controllers;

import org.example.models.Pelicula;
import org.example.services.PeliculaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/postgres/pelicula")
public class RestPelicula {
    private final PeliculaService peliculaService;
    public RestPelicula(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPeliculaPorID(@PathVariable Long id) {
        return peliculaService.obtenerPeliculaPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/eliminarPelicula/{id}")
    public ResponseEntity<Pelicula> eliminarPeliculaPorID(@PathVariable Long id) {
        return peliculaService.eliminarPelicula(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/guardarPelicula")
    public ResponseEntity<Pelicula> guardarPelicula(@RequestBody Pelicula pelicula) {
        return peliculaService.guardarPelicula(pelicula).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.badRequest().build());
    }
    @DeleteMapping("/eliminarPelicula")
    public ResponseEntity<Pelicula> eliminarPelicula(@RequestBody Pelicula pelicula) {
        return peliculaService.eliminarPelicula(pelicula).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/obtenerTodasPeliculas")
    public ResponseEntity<List<Pelicula>> obtenerTodasPeliculas() {
        return peliculaService.obtenerTodasPeliculas().map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/buscarTitulo/{titulo}")
    public ResponseEntity<Pelicula> obtenerPeliculaPorTitulo(@PathVariable String titulo) {
        return peliculaService.obtenerPeliculaPorTitulo(titulo).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
