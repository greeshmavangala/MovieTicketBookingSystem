package dto;

public class Movie {

    private int movieId;
    private String movieName;
    private String language;
    private String genre;
    private int duration;      // Duration in minutes
    private double rating;

    // Default Constructor
    public Movie() {
    }

    // Parameterized Constructor
    public Movie(int movieId,
            String movieName,
            String language,
            String genre,
            int duration) {

   this.movieId = movieId;
   this.movieName = movieName;
   this.language = language;
   this.genre = genre;
   this.duration = duration;
   this.rating = 0.0;
}	

    // Getters and Setters

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie [movieId=" + movieId +
                ", movieName=" + movieName +
                ", language=" + language +
                ", genre=" + genre +
                ", duration=" + duration + " mins" +
                ", rating=" + rating + "]";
    }
}