package com.duoc.movies.services;

import com.duoc.movies.models.MovieModel;
import com.duoc.movies.repositories.MovieRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Year;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class MoviesServiceImplTest {

    /* 
    * Simulamos la base de datos 
    */
    @Mock
    private MovieRepo repository;

    @InjectMocks
    private MoviesServiceImpl service;

    private MovieModel testMovie;

    /*
    * Se ejecuta antes de cada prueba para tener datos limpios
     */
    @BeforeEach
    void setUp() {
        testMovie = new MovieModel();
        testMovie.setId(1L);
        testMovie.setTitle("Stray Kids: The Movie");
        testMovie.setYear(Year.of(2024));
        testMovie.setDirector("Bang Chan");
        testMovie.setGenre("Musical / Documental");
        testMovie.setSynopsis("Documental sobre la gira mundial del grupo.");
    }

    @Test
    @DisplayName("Debe retornar una lista con todas las películas")
    void testGetAll() {
        Mockito.when(repository.findAll()).thenReturn(Arrays.asList(testMovie));
        List<MovieModel> result = service.getAll();

        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Stray Kids: The Movie", result.get(0).getTitle());
    }

    @Test
    @DisplayName("Debe retornar una película cuando se busca por un ID existente")
    void testGetMovieById() {
        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(testMovie));
        Optional<MovieModel> result = service.getMovieById(1L);

        Assertions.assertTrue(result.isPresent());
        Assertions.assertEquals(1L, result.get().getId());
    }

    @Test
    @DisplayName("Debe guardar y retornar una nueva película")
    @SuppressWarnings("null")
    void testNewMovie() {
        Mockito.when(repository.save(Mockito.any(MovieModel.class))).thenReturn(testMovie);
        MovieModel result = service.newMovie(testMovie);

        Assertions.assertNotNull(result);
        Assertions.assertEquals("Bang Chan", result.getDirector());
    }

    @Test
    @DisplayName("Debe actualizar una película existente")
    @SuppressWarnings("null")
    void testEditMovieSuccess() {
        MovieModel updatedDetails = new MovieModel();
        updatedDetails.setTitle("Stray Kids: World Tour");
        updatedDetails.setDirector("Lee Know");
        updatedDetails.setYear(Year.of(2025));
        updatedDetails.setGenre("Musical");
        updatedDetails.setSynopsis("Nueva versión de la gira.");

        /*
        * Simulamos que encuentra la película y luego la guarda
         */
        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(testMovie));
        Mockito.when(repository.save(Mockito.any(MovieModel.class))).thenReturn(testMovie);

        MovieModel result = service.editMovie(1L, updatedDetails);

        Assertions.assertEquals("Stray Kids: World Tour", result.getTitle());
        Assertions.assertEquals("Lee Know", result.getDirector());
    }

    @Test
    @DisplayName("Debe lanzar RuntimeException al intentar editar una película que no existe")
    void testEditMovieThrowsException() {
        Mockito.when(repository.findById(99L)).thenReturn(Optional.empty());
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            service.editMovie(99L, testMovie);
        });

        Assertions.assertEquals("Movie id 99 not found", exception.getMessage());
    }

    @Test
    @DisplayName("Debe eliminar una película llamando al repositorio")
    void testDeleteMovie() {
        service.deleteMovie(1L);
        /*
        * Verificamos que el método deleteById del repositorio fue llamado exactamente 1 vez con el ID 1L
        */
        Mockito.verify(repository, Mockito.times(1)).deleteById(1L);
    }
}