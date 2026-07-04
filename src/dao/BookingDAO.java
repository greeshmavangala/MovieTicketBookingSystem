package dao;

import java.util.HashMap;

import dto.Booking;

public class BookingDAO {

    private static HashMap<Integer, Booking> bookings = new HashMap<>();

    // Add Booking
    public void addBooking(Booking booking) {
        bookings.put(booking.getBookingId(), booking);
    }

    // Get Booking by ID
    public Booking getBooking(int bookingId) {
        return bookings.get(bookingId);
    }

    // Remove Booking
    public void removeBooking(int bookingId) {
        bookings.remove(bookingId);
    }

    // Get All Bookings
    public HashMap<Integer, Booking> getAllBookings() {
        return bookings;
    }

    // Check Booking Exists
    public boolean bookingExists(int bookingId) {
        return bookings.containsKey(bookingId);
    }
}