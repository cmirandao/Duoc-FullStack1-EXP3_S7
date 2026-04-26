package com.duoc.movies.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.movies.models.MovieModel;

public interface MovieRepo extends JpaRepository<MovieModel,Long> {

}
