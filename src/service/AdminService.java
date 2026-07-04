package service;

import java.util.ArrayList;

import dao.MovieDAO;
import dao.ShowDAO;
import dto.Movie;
import dto.Show;

public class AdminService {

    private MovieDAO movieDAO = new MovieDAO();
    private ShowDAO showDAO = new ShowDAO();

    // Add Movie
    public void addMovie(Movie movie) {
        movieDAO.addMovie(movie);
        System.out.println("Movie Added Successfully.");
    }

    // Remove Movie
    public boolean removeMovie(int movieId) {

        if (movieDAO.removeMovie(movieId)) {
            return true;
        }

        return false;
    }

    // View Movies
    public void viewMovies() {

        ArrayList<Movie> movies = movieDAO.getAllMovies();

        if (movies.isEmpty()) {
            System.out.println("No Movies Available.");
            return;
        }

        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    // Add Show
    public void addShow(Show show) {
        showDAO.addShow(show);
        System.out.println("Show Added Successfully.");
    }

    // View Shows
    public void viewShows() {

        ArrayList<Show> shows = showDAO.getAllShows();

        if (shows.isEmpty()) {
            System.out.println("No Shows Available.");
            return;
        }

        for (Show show : shows) {
            System.out.println(show);
        }
    }

    // View Seat Status
    public void viewSeatStatus(int showId) {

        BookingService bookingService = new BookingService();
        bookingService.viewSeats(showId);
    }
}