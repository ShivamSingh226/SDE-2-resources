package Entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Screen {
    private final int screenId;
    HashMap<LocalDate, List<Show>> showsByDate=new HashMap<>();
    private final List<Seat> seats;
    public Screen(int screenId,List<Seat> seats) {
        this.screenId = screenId;
        this.seats = seats;
    }

    public int getScreenId() {
        return screenId;
    }

    public List<Show> getShowByDate(LocalDate date) {
        return showsByDate.getOrDefault(date, new ArrayList<>());
    }

    public void addShow(Show show) {
        showsByDate.computeIfAbsent(show.getShowDate(),d->new ArrayList<>()).add(show);
    }

    public List<Seat> getSeats() {
        return seats;
    }
}
