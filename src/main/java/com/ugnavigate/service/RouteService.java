package com.ugnavigate.service;

import com.ugnavigate.model.Route;
import com.ugnavigate.model.Location;
import com.ugnavigate.model.CampusMap;
import com.ugnavigate.algorithms.Dijkstra;
import com.ugnavigate.algorithms.AStar;
import com.ugnavigate.algorithms.FloydWarshall;

import java.util.List;

import java.util.Map;

public class RouteService {
    private Dijkstra dijkstra;
    private AStar aStar;
    private FloydWarshall floydWarshall;

    public RouteService(Map<String, List<Dijkstra.Edge>> dijkstraGraph,
            Map<String, List<AStar.Node>> aStarGraph,
            Map<String, Double> heuristic,
            int numVertices) {
        this.dijkstra = new Dijkstra(dijkstraGraph);
        this.aStar = new AStar(aStarGraph, heuristic);
        this.floydWarshall = new FloydWarshall(numVertices);
    }

    public Map<String, Integer> findShortestRoute(String start) {
        return dijkstra.findShortestPath(start);
    }

    public List<String> findOptimalRoute(String start, String goal) {
        return aStar.findPath(start, goal);
    }

    // Add a method for FloydWarshall as needed, using int indices or String names

    public List<Route> sortRoutesByDistance(List<Route> routes) {
        // Implement sorting logic using QuickSort or MergeSort
        return routes; // Placeholder return
    }

    public List<Route> sortRoutesByArrivalTime(List<Route> routes) {
        // Implement sorting logic using QuickSort or MergeSort
        return routes; // Placeholder return
    }
}