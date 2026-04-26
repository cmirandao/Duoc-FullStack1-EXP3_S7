package com.duoc.movies.models;

import java.time.Year;

import org.springframework.hateoas.RepresentationModel;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="movie")
public class MovieModel extends RepresentationModel<MovieModel>{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Para evitar que se ingrese un Id a mano
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Column(name = "title")
    private String title;

    @NotNull(message = "El año es obligatorio")
    @Column (name = "year_movie", columnDefinition = "INT")
    private Year year_movie;

    @NotBlank(message = "El director es obligatorio")
    @Column (name = "director")
    private String director;

    @NotBlank(message = "El género es obligatorio")
    @Column (name = "genre")
    private String genre;

    @NotBlank(message = "El resumen es obligatorio")
    @Column (name = "synopsis")
    private String synopsis;

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Year getYear() {
        return year_movie;
    }
    public String getDirector() {
        return director;
    }
    public String getGenre() {
        return genre;
    }
    public String getSynopsis() {
        return synopsis;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setYear(Year year_movie) {
        this.year_movie = year_movie;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
}
