package Entities;

import Enums.City;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
    private final City city;
    private final String name;
    private final List<Screen> screens;
    public Theatre(City city, String name, List<Screen> screens) {
        this.city = city;
        this.name = name;
        this.screens = new ArrayList<Screen>(screens);
    }

    public City getCity() {
        return city;
    }

    public String getName() {
        return name;
    }

    public List<Screen> getScreens() {
        return screens;
    }
}
