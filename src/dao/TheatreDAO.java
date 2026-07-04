package dao;

import java.util.ArrayList;

import dto.Theatre;

public class TheatreDAO {

    private static ArrayList<Theatre> theatres = new ArrayList<>();

    public boolean addTheatre(Theatre theatre) {
        return theatres.add(theatre);
    }

    public Theatre getTheatreById(int theatreId) {

        for (Theatre theatre : theatres) {

            if (theatre.getTheatreId() == theatreId) {
                return theatre;
            }
        }

        return null;
    }

    public ArrayList<Theatre> getAllTheatres() {
        return theatres;
    }
}