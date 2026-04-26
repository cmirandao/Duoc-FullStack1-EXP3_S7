package com.duoc.movies.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.movies.models.MovieModel;
import com.duoc.movies.repositories.MovieRepo;

@Service
public class MoviesServiceImpl implements MoviesService {
    @Autowired
    private MovieRepo repository;

    // Get all movies
    @Override
    public List<MovieModel> getAll() {
        return repository.findAll();
    }

    //Get movie by Id
    @Override
    public Optional<MovieModel> getMovieById(Long id) {
        return repository.findById(id);
    }

    // Create a new movie
    public MovieModel newMovie(MovieModel movie) {
        return repository.save(movie);
    }

    // Update
    public MovieModel editMovie(Long id, MovieModel movieDetails) {
        MovieModel movie = repository.findById(id).orElseThrow(() -> new RuntimeException("Movie id "+id+" not found"));
        movie.setTitle(movieDetails.getTitle());
        movie.setDirector(movieDetails.getDirector());
        movie.setYear(movieDetails.getYear());
        movie.setGenre(movieDetails.getGenre());
        movie.setSynopsis(movieDetails.getSynopsis());

        return repository.save(movie);
    }

    // Delete
    public void deleteMovie(Long id) {
        repository.deleteById(id);
    }

}
