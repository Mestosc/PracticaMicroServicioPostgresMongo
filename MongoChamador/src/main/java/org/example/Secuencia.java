package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SequenceWriter;
import org.example.models.Actor;
import org.example.models.Pelicula;
import org.example.service.ConexionService;
import org.example.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class Secuencia {
    private final ConexionService conexionService;
    private final PeliculaService peliculaService;
    @Autowired
    public Secuencia(ConexionService conexionService, PeliculaService peliculaService) {
        this.conexionService = conexionService;
        this.peliculaService = peliculaService;
    }
    public void ejecutarSecuencia() {
        ObjectMapper mapper = new ObjectMapper();
        for (int i = 1; i <= 20; i++) {
            Actor actor = new Actor();
            actor.setNome("Actor " + i);
            actor.setApelidos("Apellido " + i);
            conexionService.crearActor(actor);
        }
        List<Actor> actores = conexionService.obtenerTodosActores().stream().peek(v -> v.setIdActor(null)).toList();
        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo("Pelicula 1");
        pelicula.setActores(actores.stream().filter(i -> i.getNome().endsWith("1") || i.getNome().endsWith("2") || i.getNome().endsWith("3")).toList());
        pelicula.setAno(2025L);
        conexionService.crearPelicula(pelicula);
        Pelicula pelicula1 = new Pelicula();
        pelicula1.setTitulo("Pelicula 2");
        pelicula1.setAno(2026L);
        pelicula1.setActores(actores.stream().filter(i -> i.getNome().endsWith("4") || i.getNome().endsWith("5") || i.getNome().endsWith("6")).toList());
        conexionService.crearPelicula(pelicula1);
        Pelicula obtenidaTitulo = conexionService.obtenerPeliculaPorTitulo("Pelicula 2");
        Pelicula especifica = conexionService.obtenerPeliculaPorID(1L);
        peliculaService.crearPelicula(obtenidaTitulo);
        peliculaService.crearPelicula(especifica);
        List<Pelicula> peliculas = peliculaService.obtenerTodasPeliculas();
        try (PrintWriter writer = new PrintWriter("datos.json")) {
            writer.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(peliculas));
        } catch (FileNotFoundException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        } catch (JsonProcessingException e) {
            System.out.println("Fallo al procesar el JSON de las narices");
        }


    }
}
