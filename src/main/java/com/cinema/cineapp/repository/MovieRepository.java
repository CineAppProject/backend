package com.cinema.cineapp.repository;

import com.cinema.cineapp.domain.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}

