package service;

import java.util.ArrayList;

import dao.ShowDAO;
import dto.Show;

public class ShowService {

    private ShowDAO showDAO = new ShowDAO();

    // Add Show
    public void addShow(Show show) {
        showDAO.addShow(show);
    }

    // View All Shows
    public ArrayList<Show> viewShows() {
        return showDAO.getAllShows();
    }

    // Search Show
    public Show searchShow(int showId) {
        return showDAO.getShowById(showId);
    }

    // Remove Show
    public boolean removeShow(int showId) {
        return showDAO.removeShow(showId);
    }
}