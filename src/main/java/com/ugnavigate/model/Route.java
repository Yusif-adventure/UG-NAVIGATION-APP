package com.ugnavigate.model;

import java.util.List;

public class Route {
    private Location start;
    private Location end;
    private double distance;
    private double estimatedTime;
    private List<Location> locations;

    public Route(Location start, Location end, double distance, double estimatedTime) {
        this.start = start;
        this.end = end;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
    }

    public Location getStart() {
        return start;
    }

    public Location getEnd() {
        return end;
    }

    public double getDistance() {
        return distance;
    }

    public double getEstimatedTime() {
        return estimatedTime;
    }

    public List<Location> getLocations() {
        return locations;
    }

    public void setLocations(List<Location> locations) {
        this.locations = locations;
    }

    @Override
    public String toString() {
        return "Route from " + (start != null ? start.getName() : "?") + " to " + (end != null ? end.getName() : "?") +
                ", distance=" + distance +
                ", estimatedTime=" + estimatedTime +
                ", locations=" + (locations != null ? locations.size() : 0) +
                "]";
    }
}