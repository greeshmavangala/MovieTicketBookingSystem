package main;

import java.util.ArrayList;
import java.util.Scanner;

import dto.Admin;
import dto.Booking;
import dto.Movie;
import dto.Payment;
import dto.Show;
import dto.Theatre;
import dto.User;
import service.AdminService;
import service.BookingService;
import service.MovieService;
import service.PDFService;
import service.PaymentService;
import service.ShowService;
import service.TheatreService;
import service.TicketService;
import service.UserService;

public class MovieTicketBooking {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        UserService userService = new UserService();
	        MovieService movieService = new MovieService();
	        ShowService showService = new ShowService();
	        BookingService bookingService = new BookingService();
	        PaymentService paymentService = new PaymentService();
	        PDFService pdfService = new PDFService();
	        AdminService adminService = new AdminService();
	        TheatreService theatreService = new TheatreService();
	        TicketService ticketService = new TicketService();
	        
	        theatreService.addTheatre(new Theatre(1, "PVR", "Hyderabad"));
	        theatreService.addTheatre(new Theatre(2, "INOX", "Warangal"));
	        theatreService.addTheatre(new Theatre(3, "Asian Cinemas", "Karimnagar"));
	        
	        
	        Admin admin = new Admin(1,"greeshma15","123456");
	        
	        
	        while (true) {

	            System.out.println("\n====================================");
	            System.out.println(" MOVIE TICKET BOOKING SYSTEM");
	            System.out.println("====================================");

	            System.out.println("1. User Registration");
	            System.out.println("2. User Login");
	            System.out.println("3. Admin Login");
	            System.out.println("4. Exit");

	            System.out.print("Enter Choice : ");

	            int choice = sc.nextInt();
	            sc.nextLine();
	            
	            
	            switch (choice) {

	            case 1:
	            	 System.out.println("\n===== User Registration =====");

	            	    System.out.print("Enter User ID: ");
	            	    int userId = sc.nextInt();
	            	    sc.nextLine();

	            	    System.out.print("Enter Name: ");
	            	    String name = sc.nextLine();

	            	    System.out.print("Enter Email: ");
	            	    String email = sc.nextLine();

	            	    System.out.print("Enter Password: ");
	            	    String password = sc.nextLine();

	            	    System.out.print("Enter Security Question: ");
	            	    String securityQuestion = sc.nextLine();

	            	    System.out.print("Enter Security Answer: ");
	            	    String securityAnswer = sc.nextLine();

	            	    User user = new User(
	            	            userId,
	            	            name,
	            	            email,
	            	            password,
	            	            securityQuestion,
	            	            securityAnswer);

	            	    if (userService.register(user)) {
	            	        System.out.println("Registration Successful.");
	            	    } else {
	            	        System.out.println("Email already exists.");
	            	    }

	            	    break;

	            case 2:
	            	System.out.println("\n===== User Login =====");

	                System.out.print("Enter Email: ");
	                String loginEmail = sc.nextLine();

	                System.out.print("Enter Password: ");
	                String loginPassword = sc.nextLine();

	                User loggedInUser = userService.login(loginEmail, loginPassword);

	                if (loggedInUser == null) {

	                    System.out.println("Invalid Email or Password.");
	                    break;
	                }

	                System.out.println("Login Successful.");
	                System.out.println("Welcome " + loggedInUser.getName());

	                boolean userMenu = true;

        	    	while (userMenu) {

        	    	    System.out.println("\n========== USER MENU ==========");
        	    	    System.out.println("1. View Movies");
        	    	    System.out.println("2. View Shows");
        	    	    System.out.println("3. View Seat Layout");
        	    	    System.out.println("4. Book Ticket");
        	    	    System.out.println("5. Cancel Ticket");
        	    	    System.out.println("6. Booking History");
        	    	    System.out.println("7. Change Password");
        	    	    System.out.println("8. Forgot Password");
        	    	    System.out.println("9. Rate Movie");
        	    	    System.out.println("10. Logout");

        	    	    System.out.print("Enter Choice: ");
        	    	    int userChoice = sc.nextInt();
        	    	    sc.nextLine();

        	    	    switch (userChoice) {

        	    	    case 1:

        	    	        ArrayList<Movie> movies = movieService.viewMovies();

        	    	        if (movies.isEmpty()) {
        	    	            System.out.println("No Movies Available.");
        	    	        } else {
        	    	            System.out.println("\n===== Movies =====");
        	    	            for (Movie m : movies) {
        	    	                System.out.println(m);
        	    	            }
        	    	        }

        	    	        break;

        	    	  
        	    	    case 2:

        	    	        ArrayList<Show> shows = showService.viewShows();

        	    	        if (shows.isEmpty()) {
        	    	            System.out.println("No Shows Available.");
        	    	        } else {
        	    	            System.out.println("\n===== Shows =====");
        	    	            for (Show show : shows) {
        	    	                System.out.println(show);
        	    	            }
        	    	        }

        	    	        break;

        	    	 

        	    	    case 3:

        	    	        System.out.print("Enter Show ID: ");
        	    	        int showId = sc.nextInt();
        	    	        sc.nextLine();

        	    	        bookingService.viewSeats(showId);

        	    	        break;

        	    	    case 4:

        	    	        System.out.print("Enter Booking ID: ");
        	    	        int bookingId = sc.nextInt();
        	    	        sc.nextLine();

        	    	        System.out.print("Enter Show ID: ");
        	    	        int bookingShowId = sc.nextInt();
        	    	        sc.nextLine();

        	    	        Show show = showService.searchShow(bookingShowId);

        	    	        if (show == null) {
        	    	            System.out.println("Show Not Found.");
        	    	            break;
        	    	        }

        	    	        System.out.print("Enter Number of Seats: ");
        	    	        int count = sc.nextInt();
        	    	        sc.nextLine();

        	    	        ArrayList<String> seats = new ArrayList<>();

        	    	        for (int i = 0; i < count; i++) {
        	    	            System.out.print("Enter Seat " + (i + 1) + ": ");
        	    	            seats.add(sc.nextLine().toUpperCase());
        	    	        }

        	    	        Booking booking = new Booking();
        	    	        booking.setBookingId(bookingId);
        	    	        booking.setUser(loggedInUser);
        	    	        booking.setShow(show);
        	    	        booking.setBookedSeats(seats);

        	    	        double amount = bookingService.calculateAmount(booking);

        	    	        amount = bookingService.applyWeekendPricing(amount);

        	    	        System.out.print("Enter Coupon Code (or press Enter): ");
        	    	        String coupon = sc.nextLine();

        	    	        if (!coupon.isEmpty()) {
        	    	            amount = bookingService.applyCoupon(amount, coupon);
        	    	        }

        	    	        booking.setTotalAmount(amount);

        	    	        System.out.println("Total Amount : ₹" + amount);

        	    	        System.out.println("\nSelect Payment Method");
        	    	        System.out.println("1. Card");
        	    	        System.out.println("2. UPI");
        	    	        System.out.println("3. Wallet");

        	    	        int paymentChoice = sc.nextInt();
        	    	        sc.nextLine();
        	    	        
        	    	        Payment payment = new Payment();
        	    	        payment.setBooking(booking);

        	    	        System.out.print("Enter Payment ID: ");
        	    	        payment.setPaymentId(sc.nextInt());
        	    	        sc.nextLine();

        	    	        payment.setAmount(amount);
        	    	        
        	    	        switch (paymentChoice) {

        	    	        case 1:
        	    	            paymentService.cardPayment(payment);
        	    	            break;

        	    	        case 2:
        	    	            paymentService.upiPayment(payment);
        	    	            break;

        	    	        case 3:
        	    	            paymentService.walletPayment(payment);
        	    	            break;

        	    	        default:
        	    	            System.out.println("Invalid Payment Method.");
        	    	            break;
        	    	        }
        	    	        
        	    	        booking.setBookingStatus(dto.BookingStatus.BOOKED);
        	    	        bookingService.bookTicket(booking);
        	    	        
        	    	        pdfService.generatePDF(booking);

        	    	        ticketService.generateTicket(booking);

        	    	        System.out.println("Payment Successful.");
        	    	        System.out.println(payment);
        	    	        System.out.println("Ticket Booked Successfully.");
        	    	        break;

        	    	    case 5:

        	    	        System.out.print("Enter Booking ID: ");
        	    	        int cancelBookingId = sc.nextInt();
        	    	        sc.nextLine();

        	    	        bookingService.cancelTicket(cancelBookingId);

        	    	        break;

        	    	    case 6:

        	    	        bookingService.viewBookingHistory(loggedInUser);

        	    	        break;

        	    	    case 7:

        	    	        System.out.print("Enter Old Password: ");
        	    	        String oldPassword = sc.nextLine();

        	    	        System.out.print("Enter New Password: ");
        	    	        String newPassword = sc.nextLine();

        	    	        if (userService.changePassword(loggedInUser.getEmail(), oldPassword, newPassword)) {
        	    	            System.out.println("Password Changed Successfully.");
        	    	        } else {
        	    	            System.out.println("Old Password is Incorrect.");
        	    	        }

        	    	        break;

        	    	    case 8:

        	    	        System.out.print("Enter Email: ");
        	    	        String forgotEmail = sc.nextLine();

        	    	        System.out.print("Enter Security Answer: ");
        	    	        String forgotSecurityAnswer = sc.nextLine();

        	    	        System.out.print("Enter New Password: ");
        	    	        String newPassword1 = sc.nextLine();

        	    	        if (userService.forgotPassword(forgotEmail, forgotSecurityAnswer, newPassword1)) {
        	    	            System.out.println("Password Reset Successful.");
        	    	        } else {
        	    	            System.out.println("Invalid Details.");
        	    	        }

        	    	        break;
        	    	    case 9:

        	    	        System.out.print("Enter Movie ID: ");
        	    	        int ratingMovieId = sc.nextInt();

        	    	        System.out.print("Enter Rating (1-5): ");
        	    	        int rating = sc.nextInt();
        	    	        sc.nextLine();

        	    	        System.out.println("Movie Rated Successfully.");
        	    	        System.out.println("Movie ID : " + ratingMovieId);
        	    	        System.out.println("Rating : " + rating + "/5");

        	    	        break;
        	    	        
        	    	    case 10:

        	    	        userMenu = false;
        	    	        System.out.println("Logged Out Successfully.");
        	    	        break;	

        	    	    default:
        	    	        System.out.println("Invalid Choice.");
        	    	    }
        	    	}
        	        break;

	            case 3:
	            	System.out.println("\n===== Admin Login =====");

	                System.out.print("Enter userName: ");
	                String adminUserName = sc.nextLine();

	                System.out.print("Enter Password: ");
	                String adminPassword = sc.nextLine();

	                if (admin.getUsername().equals(adminUserName)
	                        && admin.getPassword().equals(adminPassword)) {

	                	System.out.println("Admin Login Successful.");

	                	boolean adminMenu = true;

	                	while (adminMenu) {

	                	    System.out.println("\n========== ADMIN MENU ==========");
	                	    System.out.println("1. Add Movie");
	                	    System.out.println("2. Remove Movie");
	                	    System.out.println("3. View Movies");
	                	    System.out.println("4. Add Show");
	                	    System.out.println("5. View Shows");
	                	    System.out.println("6. View Collections");
	                	    System.out.println("7. View Seat Status");
	                	    System.out.println("8. Logout");

	                	    System.out.print("Enter Choice: ");
	                	    int adminChoice = sc.nextInt();
	                	    sc.nextLine();

	                	    switch (adminChoice) {

	                	    case 1:
	                	    	System.out.print("Enter Movie ID: ");
	                	        int movieId = sc.nextInt();
	                	        sc.nextLine();

	                	        System.out.print("Enter Movie Name: ");
	                	        String movieName = sc.nextLine();

	                	        System.out.print("Enter Language: ");
	                	        String language = sc.nextLine();

	                	        System.out.print("Enter Genre: ");
	                	        String genre = sc.nextLine();

	                	        System.out.print("Enter Duration (in minutes): ");
	                	        int duration = sc.nextInt();
	                	        sc.nextLine();

	                	        Movie movie = new Movie(
	                	                movieId,
	                	                movieName,
	                	                language,
	                	                genre,
	                	                duration
	                	        );

	                	        adminService.addMovie(movie);

	                	        break;

	                	    case 2:

	                	        System.out.print("Enter Movie ID: ");
	                	        int removeMovieId = sc.nextInt();
	                	        sc.nextLine();

	                	        if (movieService.removeMovie(removeMovieId)) {
	                	            System.out.println("Movie Removed Successfully.");
	                	        } else {
	                	            System.out.println("Movie Not Found.");
	                	        }

	                	        break;
	                	    	
	                	    case 3:

	                	        
	                	    	ArrayList<Movie> movies = movieService.viewMovies();

	                	    	if (movies.isEmpty()) {
	                	    	    System.out.println("No Movies Available.");
	                	    	} else {
	                	    	    System.out.println("\n===== Movies =====");

	                	    	    for (Movie m : movies) {
	                	    	        System.out.println(m);
	                	    	    }
	                	    	}
	                	        break;

	                	    case 4:

	                	        System.out.println("\n===== Add Show =====");

	                	        System.out.print("Enter Show ID: ");
	                	        int showId = sc.nextInt();
	                	        sc.nextLine();

	                	        System.out.print("Enter Movie ID: ");
	                	        int movieId1 = sc.nextInt();
	                	        sc.nextLine();

	                	        Movie m = movieService.getMovieById(movieId1);

	                	        if (m == null) {
	                	            System.out.println("Movie Not Found.");
	                	            break;
	                	        }

	                	        System.out.print("Enter Theatre ID: ");
	                	        int theatreId = sc.nextInt();
	                	        sc.nextLine();

	                	        Theatre theatre = theatreService.getTheatreById(theatreId);

	                	        if (theatre == null) {
	                	            System.out.println("Theatre Not Found.");
	                	            break;
	                	        }

	                	        System.out.print("Enter Show Date (dd-mm-yyyy): ");
	                	        String showDate = sc.nextLine();

	                	        System.out.print("Enter Show Time: ");
	                	        String showTime = sc.nextLine();

	                	        System.out.print("Enter Ticket Price: ");
	                	        double ticketPrice = sc.nextDouble();

	                	        System.out.print("Enter Number of Rows: ");
	                	        int rows = sc.nextInt();

	                	        System.out.print("Enter Number of Columns: ");
	                	        int cols = sc.nextInt();
	                	        sc.nextLine();

	                	        Show show = new Show(
	                	                showId,
	                	                m,
	                	                theatre,
	                	                showDate,
	                	                showTime,
	                	                ticketPrice,
	                	                rows,
	                	                cols
	                	        );

	                	        showService.addShow(show);

	                	        System.out.println("Show Added Successfully.");

	                	        break;

	     

	                	    case 5:

	                	        ArrayList<Show> shows = showService.viewShows();

	                	        if (shows.isEmpty()) {
	                	            System.out.println("No Shows Available.");
	                	        } else {
	                	            System.out.println("\n===== Shows =====");
	                	            for (Show s : shows) {
	                	                System.out.println(s);
	                	            }
	                	        }

	                	     
	                	        break;

	                	    case 6:

	                	        double totalCollection = 0;

	                	        for (Booking b : bookingService.getAllBookings().values()) {

	                	            if (b.getBookingStatus() == dto.BookingStatus.BOOKED) {
	                	                totalCollection += b.getTotalAmount();
	                	            }
	                	        }

	                	        System.out.println("Total Collection : ₹" + totalCollection);

	                	        break;
	                	        
	                	        
	                	    case 7:

	                	        System.out.print("Enter Show ID: ");
	                	        int showId1 = sc.nextInt();
	                	        sc.nextLine();

	                	        bookingService.viewSeats(showId1);

	                	        break;
	                	  

	                	    case 8:

	                	        adminMenu = false;
	                	        System.out.println("Logged Out Successfully.");
	                	        break;

	                	    default:
	                	        System.out.println("Invalid Choice.");
	                	    }
	                	}

	                    

	                } else {

	                    System.out.println("Invalid Admin Credentials.");
	                }

	                break;


	            case 4:

	                System.out.println("Thank You...");
	                System.exit(0);

	            default:

	                System.out.println("Invalid Choice");

	            }
	            

	        }
	        
	    }
	    

	}
	

