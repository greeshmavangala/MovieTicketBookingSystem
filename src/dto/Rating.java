package dto;

public class Rating {

    private int userId;
    private int movieId;
    private double rating;

    // Default Constructor
    public Rating() {

    }

    // Parameterized Constructor
    public Rating(int userId, int movieId, double rating) {
        this.userId = userId;
        this.movieId = movieId;
        this.rating = rating;
    }

    // Getters and Setters

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Rating [userId=" + userId +
                ", movieId=" + movieId +
                ", rating=" + rating + "]";
    }
}