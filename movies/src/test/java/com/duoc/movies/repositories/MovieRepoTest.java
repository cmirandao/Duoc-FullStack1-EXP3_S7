package com.duoc.movies.repositories;

import com.duoc.movies.models.MovieModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Year;
import java.util.Optional;

/* 
* @DataJpaTest configura una base de datos en memoria exclusivamente para pruebas
* Ademas forzamos a que no utilice data.sql, a que hibernate cree la tabla para el test
* y a usar la nomenclatura de H2 y no la de Oracle 
*/
@DataJpaTest(properties = {
    "spring.sql.init.mode=never",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class MovieRepoTest {

    @Autowired
    private MovieRepo repository;

    @Test
    @DisplayName("Debe guardar una película en la base de datos")
    void testSaveMovie() {
        MovieModel movie = new MovieModel();
        movie.setTitle("Kuromi's Adventure");
        movie.setYear(Year.of(2025));
        movie.setDirector("Sanrio");
        movie.setGenre("Animación");
        movie.setSynopsis("Las travesuras de Kuromi.");

        MovieModel savedMovie = repository.save(movie);

        /* Comprobamos que la base de datos le asignó un ID */
        Assertions.assertNotNull(savedMovie.getId());
        Assertions.assertEquals("Kuromi's Adventure", savedMovie.getTitle());
    }

    @Test
    @DisplayName("Debe encontrar una película por su ID")
    void testFindById() {
        MovieModel movie = new MovieModel();
        movie.setTitle("Prueba");
        movie.setYear(Year.of(2020));
        movie.setDirector("Director");
        movie.setGenre("Drama");
        movie.setSynopsis("Sinopsis de prueba");
        MovieModel savedMovie = repository.save(movie);

        /* Extraemos el ID y nos aseguramos que no es nulo */
        Long id = savedMovie.getId();
        Assertions.assertNotNull(id);

        Optional<MovieModel> foundMovie = repository.findById(id);

        Assertions.assertTrue(foundMovie.isPresent());
        Assertions.assertEquals("Prueba", foundMovie.get().getTitle());
    }

    @Test
    @DisplayName("Debe eliminar una película de la base de datos")
    void testDeleteMovie() {
        MovieModel movie = new MovieModel();
        movie.setTitle("Para Eliminar");
        movie.setYear(Year.of(2020));
        movie.setDirector("Director");
        movie.setGenre("Acción");
        movie.setSynopsis("Sinopsis");
        MovieModel savedMovie = repository.save(movie);

        /* Extraemos el ID y nos aseguramos que no es nulo */
        Long id = savedMovie.getId();
        Assertions.assertNotNull(id);

        repository.deleteById(id);

        Optional<MovieModel> deletedMovie = repository.findById(id);
        Assertions.assertFalse(deletedMovie.isPresent());
    }
}