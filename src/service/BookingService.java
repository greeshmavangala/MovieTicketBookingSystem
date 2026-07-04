package service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;

import dao.BookingDAO;
import dao.ShowDAO;
import dto.Booking;
import dto.SeatType;
import dto.Show;

public class BookingService {

    private BookingDAO bookingDAO = new BookingDAO();
    private ShowDAO showDAO = new ShowDAO();
    
    
 // View Seat Status
    public void viewSeats(int showId) {

        Show show = showDAO.getShowById(showId);

        if (show == null) {
            System.out.println("Show Not Found...");
            return;
        }

        boolean[][] seats = show.getSeats();

        System.out.println("\n========= Seat Layout =========");

        for (int i = 0; i < seats.length; i++) {

            char row = (char) ('A' + i);

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j]) {
                    System.out.print(row + "" + (j + 1) + "(X) ");
                } else {
                    System.out.print(row + "" + (j + 1) + "(O) ");
                }
            }

            System.out.println();
        }
    }
    
    
 // Check Seat Availability
 	 public boolean isSeatAvailable(int showId, int row, int column) {

        Show show = showDAO.getShowById(showId);

        if (show == null) {
            return false;
        }

        return !show.getSeats()[row][column];
    }		
 	 
 	 
 	// Convert Seat Name to Array Index
 	public int[] getSeatIndex(String seatNumber) {

 	    seatNumber = seatNumber.toUpperCase();

 	    int row = seatNumber.charAt(0) - 'A';
 	    int column = Integer.parseInt(seatNumber.substring(1)) - 1;

 	    return new int[] { row, column };
 	}
 	
 	
 	public boolean bookTicket(Booking booking) {

 	    Show show = booking.getShow();

 	    boolean[][] seats = show.getSeats();

 	    ArrayList<String> bookedSeats = booking.getBookedSeats();

 	    // Check all seats are available
 	    for (String seat : bookedSeats) {

 	        int[] index = getSeatIndex(seat);

 	        int row = index[0];
 	        int column = index[1];

 	        if (seats[row][column]) {
 	            System.out.println(seat + " is already booked.");
 	            return false;
 	        }
 	    }

 	    // Lock all seats
 	    for (String seat : bookedSeats) {

 	        int[] index = getSeatIndex(seat);

 	        seats[index[0]][index[1]] = true;
 	    }

 	    bookingDAO.addBooking(booking);

 	    booking.getUser().getBookingHistory().add(booking.getBookingId());

 	    System.out.println("Booking Successful!");

 	    return true;
 	}	
 	
 	
 	public double calculateAmount(Booking booking) {

 	    double totalAmount = 0;

 	    Show show = booking.getShow();

 	    SeatType[][] seatTypes = show.getSeatTypes();

 	    for (String seat : booking.getBookedSeats()) {

 	        int[] index = getSeatIndex(seat);

 	        int row = index[0];
 	        int column = index[1];

 	        SeatType type = seatTypes[row][column];

 	        switch (type) {

 	            case VIP:
 	                totalAmount += 500;
 	                break;

 	            case PREMIUM:
 	                totalAmount += 350;
 	                break;

 	            case NORMAL:
 	                totalAmount += 200;
 	                break;
 	        }
 	    }

 	    return totalAmount;
 	}
 	
 	//Cancel Ticket
 	public boolean cancelTicket(int bookingId) {

 	    Booking booking = bookingDAO.getBooking(bookingId);

 	    if (booking == null) {
 	        System.out.println("Booking Not Found...");
 	        return false;
 	    }

 	    Show show = booking.getShow();

 	    boolean[][] seats = show.getSeats();

 	    // Unlock booked seats
 	    for (String seat : booking.getBookedSeats()) {

 	        int[] index = getSeatIndex(seat);

 	        seats[index[0]][index[1]] = false;
 	    }

 	    booking.setBookingStatus(dto.BookingStatus.CANCELLED);

 	    System.out.println("Ticket Cancelled Successfully.");

 	    return true;
 	}
 	
 	//View Booking Hitsory
 	
 	public void viewBookingHistory(dto.User user) {

 	    if (user.getBookingHistory().isEmpty()) {

 	        System.out.println("No Bookings Found.");
 	        return;
 	    }

 	    System.out.println("===== Booking History =====");

 	    for (Integer bookingId : user.getBookingHistory()) {

 	        Booking booking = bookingDAO.getBooking(bookingId);

 	        if (booking != null) {
 	            System.out.println(booking);
 	        }
 	    }
 	}
 	
 	//Weekends prices
 	
 	public double applyWeekendPricing(double amount) {

 	    DayOfWeek day = LocalDate.now().getDayOfWeek();

 	    if (day == DayOfWeek.SATURDAY ||
 	        day == DayOfWeek.SUNDAY) {

 	        amount += amount * 0.20;
 	    }

 	    return amount;
 	}
 	
 	
 	//apply coupon 
 	public double applyCoupon(double amount, String couponCode) {

 	    if (couponCode.equalsIgnoreCase("WELCOME10")) {

 	        amount -= amount * 0.10;
 	    }
 	    else if (couponCode.equalsIgnoreCase("MOVIE20")) {

 	        amount -= amount * 0.20;
 	    }

 	    return amount;
 	}
 	
 	public java.util.HashMap<Integer, Booking> getAllBookings() {
 	    return bookingDAO.getAllBookings();
 	}


	
}


