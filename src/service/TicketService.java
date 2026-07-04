package service;

import java.io.FileWriter;
import java.io.IOException;

import dto.Booking;

public class TicketService {

    public void generateTicket(Booking booking) {

        try {

            FileWriter writer = new FileWriter("Ticket_" + booking.getBookingId() + ".txt");

            writer.write("========== MOVIE TICKET ==========\n");
            writer.write("Booking ID : " + booking.getBookingId() + "\n");
            writer.write("Customer : " + booking.getUser().getName() + "\n");
            writer.write("Movie : " + booking.getShow().getMovie().getMovieName() + "\n");
            writer.write("Theatre : " + booking.getShow().getTheatre().getTheatreName() + "\n");
            writer.write("Show Date : " + booking.getShow().getShowDate() + "\n");
            writer.write("Show Time : " + booking.getShow().getShowTime() + "\n");
            writer.write("Seats : " + booking.getBookedSeats() + "\n");
            writer.write("Amount : ₹" + booking.getTotalAmount() + "\n");
            writer.write("Status : " + booking.getBookingStatus());

            writer.close();

            System.out.println("Ticket Generated Successfully.");

        } catch (IOException e) {

            System.out.println("Error Generating Ticket.");
        }
    }
}