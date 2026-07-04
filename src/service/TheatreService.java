package service;

import java.util.ArrayList;

import dao.TheatreDAO;
import dto.Theatre;

public class TheatreService {

    private TheatreDAO theatreDAO = new TheatreDAO();

    public boolean addTheatre(Theatre theatre) {
        return theatreDAO.addTheatre(theatre);
    }

    public Theatre getTheatreById(int theatreId) {
        return theatreDAO.getTheatreById(theatreId);
    }

    public ArrayList<Theatre> viewTheatres() {
        return theatreDAO.getAllTheatres();
    }
}