package com.duoc.movies.controllers;
import org.springframework.hateoas.EntityModel;
/* Provee linkTo() y methodOn() para construir urls y leer de forma dinamica las anotaciones @GetMapping y @RequestMapping */
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.duoc.movies.exceptions.MovieNotFoundException;
import com.duoc.movies.models.MovieModel;
import com.duoc.movies.services.MoviesService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MoviesController {
        @Autowired
        private MoviesService service;

        @GetMapping
        public List<MovieModel> getAll() {
                return service.getAll();
        }

        @GetMapping("/{id}")
        @SuppressWarnings("null")
        public ResponseEntity<EntityModel<MovieModel>> getMovieById(@PathVariable Long id) {
                MovieModel movie = service.getMovieById(id)
                                .orElseThrow(() -> new MovieNotFoundException(
                                                "No se encontró la película con el ID: " + id));
                EntityModel<MovieModel> resource = EntityModel.of(movie);

                // 1. Enlace a sí misma (self)
                resource.add(linkTo(methodOn(MoviesController.class).getMovieById(id)).withSelfRel());

                // 2. Enlace indicando cómo editar esta película (pasamos null en el body porque
                // solo nos importa armar la URL)
                resource.add(linkTo(methodOn(MoviesController.class).editMovie(id, null)).withRel("edit-movie"));

                // 3. Enlace indicando cómo eliminarla
                resource.add(linkTo(methodOn(MoviesController.class).deleteMovie(id)).withRel("delete-movie"));

                // 4. Enlace para volver a ver todas las películas
                resource.add(linkTo(methodOn(MoviesController.class).getAll()).withRel("all-movies"));

                return ResponseEntity.ok(resource);

        }

        // Se agrega @Valid en los metodos POST y PUT para validar datos
        @PostMapping
        public ResponseEntity<MovieModel> newMovie(@Valid @RequestBody MovieModel movie) {
                return ResponseEntity.ok(service.newMovie(movie));
        }

        @PutMapping("/edit/{id}")
        public ResponseEntity<MovieModel> editMovie(@PathVariable Long id,
                        @Valid @RequestBody MovieModel movieDetails) {
                return ResponseEntity.ok(service.editMovie(id, movieDetails));
        }

        @DeleteMapping("/delete/{id}")
        public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
                service.deleteMovie(id);
                return ResponseEntity.noContent().build();
        }

}
