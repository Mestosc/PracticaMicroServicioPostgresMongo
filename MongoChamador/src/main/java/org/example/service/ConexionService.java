package org.example.service;

import org.example.models.Actor;
import org.example.models.Pelicula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {
    @Autowired
    private RestTemplate restTemplate;

    private final String POSTGRES_PELICULAS_URL = "http://localhost:8081/postgres/pelicula/";
    private final String POSTGRES_ACTORES_URL = "http://localhost:8081/postgres/actor/";
    public List<Actor> obtenerTodosActores() {
        try {
            String url = POSTGRES_ACTORES_URL + "obtenerTodosActores";
            ResponseEntity<List<Actor>> response = restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Actor>>() {});
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al obtener actores: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return Collections.emptyList();
        }
    }

    public Actor obtenerActorPorID(Long id) {
        try {
            String url = POSTGRES_ACTORES_URL + id;
            ResponseEntity<Actor> response = restTemplate.exchange(url, HttpMethod.GET, null, Actor.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al obtener actor por ID: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return null;
        }
    }
    public Pelicula obtenerPeliculaPorID(Long id) {
        try {
            String url = POSTGRES_PELICULAS_URL + id;
            ResponseEntity<Pelicula> response = restTemplate.exchange(url, HttpMethod.GET, null, Pelicula.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al obtener actor por ID: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return null;
        }
    }
    public Actor crearActor(Actor actor) {
        try {
            String url = POSTGRES_ACTORES_URL + "guardarActor";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Actor> request = new HttpEntity<>(actor,headers);
            ResponseEntity<Actor> response = restTemplate.exchange(url,HttpMethod.POST,request,Actor.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al crear actor: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return null;
        }
    }
    public Pelicula crearPelicula(Pelicula pelicula) {
        try {
            String url = POSTGRES_PELICULAS_URL + "guardarPelicula";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Pelicula> request = new HttpEntity<>(pelicula,headers);
            ResponseEntity<Pelicula> response = restTemplate.exchange(url,HttpMethod.POST,request,Pelicula.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al crear pelicula: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return null;
        }
    }
    public List<Pelicula> obtenerTodasPeliculas() {
        try {
            String url = POSTGRES_PELICULAS_URL + "obtenerTodasPeliculas";
            ResponseEntity<List<Pelicula>> peliculas = restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Pelicula>>() {});
            return peliculas.getBody() != null ? peliculas.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Fallo al obtener peliculas : " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return Collections.emptyList();
        }
    }
    public Pelicula obtenerPeliculaPorTitulo(String titulo) {
        try {
            String url = POSTGRES_PELICULAS_URL + "buscarTitulo/" + titulo;
            ResponseEntity<Pelicula> response = restTemplate.exchange(url, HttpMethod.GET, null, Pelicula.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("Error al obtener pelicula por titulo: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return null;
        }
    }

}
