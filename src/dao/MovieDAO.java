package dao;

import java.util.ArrayList;

import dto.Movie;

public class MovieDAO {

    private static ArrayList<Movie> movies = new ArrayList<>();

    // Add Movie
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    // Get All Movies
    public ArrayList<Movie> getAllMovies() {
        return movies;
    }

    // Search Movie by ID
    public Movie getMovieById(int movieId) {

        for (Movie movie : movies) {

            if (movie.getMovieId() == movieId) {
                return movie;
            }
        }

        return null;
    }

    // Remove Movie
    public boolean removeMovie(int movieId) {

        for (int i = 0; i < movies.size(); i++) {

            if (movies.get(i).getMovieId() == movieId) {

                movies.remove(i);
                return true;
            }
        }

        return false;
    }
}