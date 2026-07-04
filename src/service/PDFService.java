package service;

import java.io.FileOutputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import dto.Booking;

public class PDFService {

    public void generatePDF(Booking booking) {

        try {

            Document document = new Document();

            PdfWriter.getInstance(document,
                    new FileOutputStream("Ticket_" + booking.getBookingId() + ".pdf"));

            document.open();

            document.add(new Paragraph("MOVIE TICKET"));
            document.add(new Paragraph("--------------------------------"));
            document.add(new Paragraph("Booking ID : " + booking.getBookingId()));
            document.add(new Paragraph("Customer : " + booking.getUser().getName()));
            document.add(new Paragraph("Movie : "
                    + booking.getShow().getMovie().getMovieName()));
            document.add(new Paragraph("Theatre : "
                    + booking.getShow().getTheatre().getTheatreName()));
            document.add(new Paragraph("Date : "
                    + booking.getShow().getShowDate()));
            document.add(new Paragraph("Time : "
                    + booking.getShow().getShowTime()));
            document.add(new Paragraph("Seats : "
                    + booking.getBookedSeats()));
            document.add(new Paragraph("Amount : ₹"
                    + booking.getTotalAmount()));
            document.add(new Paragraph("Status : "
                    + booking.getBookingStatus()));

            document.close();

            System.out.println("PDF Ticket Generated Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}