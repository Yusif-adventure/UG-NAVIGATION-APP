package com.ugnavigate.algorithms;

import com.ugnavigate.model.Landmark;
import com.ugnavigate.model.Route;
import com.ugnavigate.model.CampusMap;

import java.util.ArrayList;
import java.util.List;

public class LandmarkSearch {

    private CampusMap campusMap;

    public LandmarkSearch(CampusMap campusMap) {
        this.campusMap = campusMap;
    }

    public List<Route> findRoutesByLandmark(String landmarkName) {
        List<Route> routes = new ArrayList<>();
        Landmark landmark = campusMap.getLandmarkByName(landmarkName);

        if (landmark != null) {
            for (Route route : campusMap.getRoutes()) {
                if (routePassesLandmark(route, landmark)) {
                    routes.add(route);
                }
            }
        }

        return routes;
    }

    private boolean routePassesLandmark(Route route, Landmark landmark) {
        // Logic to determine if the route passes through or near the landmark
        // This could involve checking the locations in the route against the landmark's coordinates
        return route.getLocations().stream()
                .anyMatch(location -> location.getCoordinates().equals(landmark.getCoordinates()));
    }
}