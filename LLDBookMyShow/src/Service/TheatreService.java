package Service;

import Entities.Movie;
import Entities.Screen;
import Entities.Show;
import Entities.Theatre;
import Enums.City;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TheatreService {
    HashMap<City, List<Theatre>> theatreByCity = new HashMap<>();
    public void addTheatre(Theatre theatre){
        theatreByCity.computeIfAbsent(theatre.getCity(),d->new ArrayList<>()).add(theatre);
    }
    public List<Movie> getMovies(City city,LocalDate date){
        List<Movie> movies = new ArrayList<>();
        List<Theatre> theatreList = theatreByCity.getOrDefault(city,List.of());
        for(Theatre theatre:theatreList){
            for(Screen screen:theatre.getScreens()){
                for(Show show:screen.getShowByDate(date)){
                    movies.add(show.getMovie());
                }
            }
        }
        return movies;
    }
    public List<Theatre> getTheatreByCity(City city, Movie movie, LocalDate date){
        List<Theatre> theatres=theatreByCity.getOrDefault(city,List.of());
        return theatres.stream().filter(a->a.getScreens().stream().anyMatch(b->b.getShowByDate(date).stream().anyMatch(c->c.getMovie().equals(movie)))).toList();
    }
    public List<Show> getShowsByTheatre(Theatre theatre, Movie movie, LocalDate date){
        List<Show> shows = new ArrayList<>();
        for(Screen screen:theatre.getScreens()){
            for(Show show:screen.getShowByDate(date)){
                if(show.getMovie().equals(movie)){
                    shows.add(show);
                }
            }
        }
        return shows;
    }

}
