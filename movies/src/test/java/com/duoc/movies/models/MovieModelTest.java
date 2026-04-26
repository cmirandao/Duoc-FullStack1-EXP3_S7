package com.duoc.movies.models;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Year;

class MovieModelTest {

    @Test
    @DisplayName("Test para verificar los Getters y Setters de MovieModel")
    void testMovieModelGettersAndSetters() {
        MovieModel movie = new MovieModel();
        Long expectedId = 1L;
        String expectedTitle = "Tokyo Revengers: Halloween Sangriento";
        Year expectedYear = Year.of(2023);
        String expectedDirector = "Tsutomu Hanabusa";
        String expectedGenre = "Acción / Drama";
        String expectedSynopsis = "Takemichi viaja al pasado para salvar a sus amigos.";

        movie.setId(expectedId);
        movie.setTitle(expectedTitle);
        movie.setYear(expectedYear);
        movie.setDirector(expectedDirector);
        movie.setGenre(expectedGenre);
        movie.setSynopsis(expectedSynopsis);

        Assertions.assertEquals(expectedId, movie.getId());
        Assertions.assertEquals(expectedTitle, movie.getTitle());
        Assertions.assertEquals(expectedYear, movie.getYear());
        Assertions.assertEquals(expectedDirector, movie.getDirector());
        Assertions.assertEquals(expectedGenre, movie.getGenre());
        Assertions.assertEquals(expectedSynopsis, movie.getSynopsis());
    }
}