package com.moodmovie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.moodmovie.model.Movie;
import com.moodmovie.service.MovieService;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    @GetMapping("/all")
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
    
    @GetMapping("/mood/{mood}")
    public List<Movie> getMoviesByMood(@PathVariable String mood) {
        return movieService.getMoviesByMood(mood);
    }
    
    @GetMapping("/moods")
    public List<String> getAllMoods() {
        return movieService.getAllMoods();
    }
    
    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam(required = false) String mood) {
        if (mood == null || mood.trim().isEmpty()) {
            return movieService.getAllMovies();
        }
        return movieService.getMoviesByMood(mood);
    }
}