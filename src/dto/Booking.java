package dto;

import java.util.ArrayList;

public class Booking {

    private int bookingId;
    private User user;
    private Show show;
    private ArrayList<String> bookedSeats;
   
    private double totalAmount;
    private BookingStatus bookingStatus;

   
    public Booking() {
    }

  
    public Booking(int bookingId, User user, Show show,  ArrayList<String> bookedSeats,
                   double totalAmount,
                   BookingStatus bookingStatus) {

        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.setBookedSeats(bookedSeats);
        
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
    }

   

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId +
                ", user=" + user.getName() +
                ", movie=" + show.getMovie().getMovieName() +
                ", bookedSeats=" + bookedSeats +	
                
                ", totalAmount=" + totalAmount +
                ", bookingStatus=" + bookingStatus + "]";
    }

	public ArrayList<String> getBookedSeats() {
		return bookedSeats;
	}

	public void setBookedSeats(ArrayList<String> bookedSeats) {
		this.bookedSeats = bookedSeats;
	}
}