package com.ugnavigate.algorithms;

import java.util.*;

public class Dijkstra {
    private final Map<String, List<Edge>> graph;

    public Dijkstra(Map<String, List<Edge>> graph) {
        this.graph = graph;
    }

    public Map<String, Integer> findShortestPath(String start) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));
        Set<String> visited = new HashSet<>();

        for (String vertex : graph.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        priorityQueue.add(new Edge(start, 0));

        while (!priorityQueue.isEmpty()) {
            Edge currentEdge = priorityQueue.poll();
            String currentVertex = currentEdge.getDestination();

            if (visited.contains(currentVertex)) {
                continue;
            }
            visited.add(currentVertex);

            for (Edge edge : graph.get(currentVertex)) {
                String neighbor = edge.getDestination();
                int newDist = distances.get(currentVertex) + edge.getWeight();

                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    priorityQueue.add(new Edge(neighbor, newDist));
                }
            }
        }
        return distances;
    }

    public static class Edge {
        private final String destination;
        private final int weight;

        public Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }

        public String getDestination() {
            return destination;
        }

        public int getWeight() {
            return weight;
        }
    }
}