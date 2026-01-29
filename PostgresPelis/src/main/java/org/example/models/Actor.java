package org.example.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "actores")
public class Actor {
    @Id
    @Column(name = "idactor")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idActor;
    private String nome;
    private String apelidos;
    private String nacionalidade;
    @ManyToOne
    private Pelicula pelicula;
}
