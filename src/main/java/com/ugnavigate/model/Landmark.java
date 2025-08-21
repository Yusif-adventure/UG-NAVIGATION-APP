package com.ugnavigate.model;

public class Landmark {
    private String name;
    private Location location;

    public Landmark(String name, Location location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public String getCoordinates() {
        return location.getCoordinates();
    }
}