package com.ugnavigate.model;

import java.util.*;

public class CampusMap {
    private List<Location> locations;
    private List<Route> routes;
    private List<Landmark> landmarks;

    public CampusMap() {
        this.locations = new ArrayList<>();
        this.routes = new ArrayList<>();
        this.landmarks = new ArrayList<>();
    }

    public List<Location> getLocations() {
        return locations;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public List<Landmark> getLandmarks() {
        return landmarks;
    }

    public Landmark getLandmarkByName(String name) {
        for (Landmark l : landmarks) {
            if (l.getName().equalsIgnoreCase(name))
                return l;
        }
        return null;
    }

    public void addLocation(Location location) {
        locations.add(location);
    }

    public void addRoute(Route route) {
        routes.add(route);
    }

    public void addLandmark(Landmark landmark) {
        landmarks.add(landmark);
    }
}