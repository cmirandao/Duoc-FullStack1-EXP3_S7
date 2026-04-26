package com.duoc.movies.controllers;

import com.duoc.movies.models.MovieModel;
import com.duoc.movies.services.MoviesService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Year;
import java.util.Arrays;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/*
* @WebMvcTest carga solo la capa web (Controladores)
 */
@WebMvcTest(controllers = MoviesController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})
class MoviesControllerTest {

    @Autowired
    /*
    * Simula las peticiones de Postman
     */
    private MockMvc mockMvc;

    @MockBean
    /*
    * Simulamos el servicio
     */
    private MoviesService service;

    @Autowired
    private ObjectMapper objectMapper;

    private MovieModel testMovie;

    @BeforeEach
    void setUp() {
        testMovie = new MovieModel();
        testMovie.setId(1L);
        testMovie.setTitle("Tokyo Revengers");
        testMovie.setYear(Year.of(2021));
        testMovie.setDirector("Tsutomu Hanabusa");
        testMovie.setGenre("Acción");
        testMovie.setSynopsis("Viaje en el tiempo para salvar a sus amigos.");
    }

    @Test
    @DisplayName("GET /api/movies - Debe retornar lista de películas y status 200")
    void testGetAllMovies() throws Exception {
        Mockito.when(service.getAll()).thenReturn(Arrays.asList(testMovie));

        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Tokyo Revengers"));
    }

    @Test
    @DisplayName("GET /api/movies/{id} - Debe retornar una película por su ID")
    void testGetMovieById() throws Exception {
        Mockito.when(service.getMovieById(1L)).thenReturn(Optional.of(testMovie));

        mockMvc.perform(get("/api/movies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.director").value("Tsutomu Hanabusa"))
                .andExpect(jsonPath("$._links.self.href").exists())
                .andExpect(jsonPath("$._links.edit-movie.href").exists())
                .andExpect(jsonPath("$._links.delete-movie.href").exists())
                .andExpect(jsonPath("$._links.all-movies.href").exists());
    }

    @Test
    @DisplayName("POST /api/movies - Debe crear una película y retornar status 200")
    @SuppressWarnings("null")
    void testNewMovie() throws Exception {
        Mockito.when(service.newMovie(Mockito.any(MovieModel.class))).thenReturn(testMovie);

        mockMvc.perform(post("/api/movies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testMovie)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Tokyo Revengers"));
    }

    @Test
    @DisplayName("DELETE /api/movies/delete/{id} - Debe eliminar película y retornar status 204 (No Content)")
    void testDeleteMovie() throws Exception {
        mockMvc.perform(delete("/api/movies/delete/1"))
                .andExpect(status().isNoContent());

        Mockito.verify(service, Mockito.times(1)).deleteMovie(1L);
    }
}