package dao;

import java.util.ArrayList;

import dto.Show;

public class ShowDAO {

    private static ArrayList<Show> shows = new ArrayList<>();

    // Add Show
    public boolean addShow(Show show) {
        return shows.add(show);
    }

    // Get All Shows
    public ArrayList<Show> getAllShows() {
        return shows;
    }

    // Search Show
    public Show getShowById(int showId) {

        for (Show show : shows) {

            if (show.getShowId() == showId) {
                return show;
            }
        }

        return null;
    }

    // Remove Show
    public boolean removeShow(int showId) {

        Show show = getShowById(showId);

        if (show != null) {
            shows.remove(show);
            return true;
        }

        return false;
    }
}