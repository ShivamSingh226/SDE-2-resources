package Controllers;

import Entities.Movie;
import Entities.Show;
import Entities.Theatre;
import Enums.City;
import Service.TheatreService;

import java.time.LocalDate;
import java.util.List;

public class TheatreController {
    private final TheatreService theatreService;
    public TheatreController(){
        this.theatreService = new TheatreService();
    }
    public void addTheatre(Theatre theatre) {
        theatreService.addTheatre(theatre);
    }

    public List<Movie> getMovies(City city, LocalDate date) {
        return theatreService.getMovies(city, date);
    }

    public List<Theatre> getTheatres(City city, Movie movie, LocalDate date) {
        return theatreService.getTheatreByCity(city, movie, date);
    }

    public List<Show> getShows(Movie movie, LocalDate date, Theatre theatre) {
        return theatreService.getShowsByTheatre(theatre,movie, date);
    }
}
