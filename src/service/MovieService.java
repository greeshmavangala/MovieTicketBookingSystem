package service;

import java.util.ArrayList;


import dao.MovieDAO;
import dto.Movie;

public class MovieService {

    private MovieDAO movieDAO = new MovieDAO();

    // Add Movie
    public void addMovie(Movie movie) {
        movieDAO.addMovie(movie);
    }

    // View All Movies
    public ArrayList<Movie> viewMovies() {
        return movieDAO.getAllMovies();
    }

    // Search Movie
    public Movie getMovieById(int movieId) {
        return movieDAO.getMovieById(movieId);
    }
   

    // Remove Movie
    public boolean removeMovie(int movieId) {
        return movieDAO.removeMovie(movieId);
    }
}