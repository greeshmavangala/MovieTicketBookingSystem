package dto;

import java.util.ArrayList;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private ArrayList<Integer> bookingHistory;
    private String securityQuestion;
    private String securityAnswer;

  
    public User() {
        bookingHistory = new ArrayList<>();
    }

  
    public User(int userId, String name, String email, String password ,String securityQuestion ,String securityAnswer) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.bookingHistory = new ArrayList<>();
        this.securityQuestion=securityQuestion;
        this.securityAnswer=securityAnswer;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<Integer> getBookingHistory() {
        return bookingHistory;
    }

    public void setBookingHistory(ArrayList<Integer> bookingHistory) {
        this.bookingHistory = bookingHistory;
    }


	public String getSecurityQuestion() {
		return securityQuestion;
	}

	public void setSecurityQuestion(String securityQuestion) {
		this.securityQuestion = securityQuestion;
	}

	public String getSecurityAnswer() {
		return securityAnswer;
	}

	public void setSecurityAnswer(String securityAnswer) {
		this.securityAnswer = securityAnswer;
	}
	
	 @Override
	    public String toString() {
	        return "User [userId=" + userId +
	                ", name=" + name +
	                ", email=" + email +
	                ", bookingHistory=" + bookingHistory + "]";
	    }
	 
}