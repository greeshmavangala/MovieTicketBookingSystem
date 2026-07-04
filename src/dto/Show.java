package dto;

public class Show {

    private int showId;
    private Movie movie;
    private Theatre theatre;
    private String showDate;
    private String showTime;

    
    private boolean[][] seats;
    
    private SeatType[][] seatTypes;

    private double ticketPrice;

    
    public Show() {
    	
    }

   
    public Show(int showId, Movie movie, Theatre theatre,
                String showDate, String showTime, double ticketPrice,
                int rows, int cols) {

        this.showId = showId;
        this.movie = movie;
        this.theatre = theatre;
    
        this.showDate = showDate;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;

        // Creating seat matrix
        seats = new boolean[rows][cols];
        seatTypes = new SeatType[rows][cols];
        initializeSeatTypes(rows, cols);
    }
    
    private void initializeSeatTypes(int rows, int cols) {

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (i == 0) {
                    seatTypes[i][j] = SeatType.VIP;
                } else if (i == 1 || i == 2) {
                    seatTypes[i][j] = SeatType.PREMIUM;
                } else {
                    seatTypes[i][j] = SeatType.NORMAL;
                }
            }
        }
    }

   

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public void setTheatre(Theatre theatre) {
        this.theatre = theatre;
    }

    public String getShowDate() {
        return showDate;
    }

    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public boolean[][] getSeats() {
        return seats;
    }

    public void setSeats(boolean[][] seats) {
        this.seats = seats;
    }
    
    public SeatType[][] getSeatTypes() {
        return seatTypes;
    }

    public void setSeatTypes(SeatType[][] seatTypes) {
        this.seatTypes = seatTypes;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Show [showId=" + showId +
                ", movie=" + movie.getMovieName() +
                ", theatre=" + theatre.getTheatreName() +
                ", date=" + showDate +
                ", time=" + showTime +
                ", ticketPrice=" + ticketPrice + "]";
    }
}