package com.ugnavigate.algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class AStar {

    public static class Node implements Comparable<Node> {
        String name;
        double gCost; // Cost from start to this node
        double hCost; // Heuristic cost to goal
        double fCost; // Total cost
        Node parent;

        Node(String name) {
            this.name = name;
            this.gCost = Double.MAX_VALUE;
            this.hCost = 0;
            this.fCost = Double.MAX_VALUE;
            this.parent = null;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.fCost, other.fCost);
        }
    }

    private Map<String, List<Node>> graph;
    private Map<String, Double> heuristic;

    public AStar(Map<String, List<Node>> graph, Map<String, Double> heuristic) {
        this.graph = graph;
        this.heuristic = heuristic;
    }

    public List<String> findPath(String start, String goal) {
        PriorityQueue<Node> openSet = new PriorityQueue<>();
        Map<String, Node> allNodes = new HashMap<>();

        Node startNode = new Node(start);
        startNode.gCost = 0;
        startNode.hCost = heuristic.get(start);
        startNode.fCost = startNode.hCost;
        openSet.add(startNode);
        allNodes.put(start, startNode);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.name.equals(goal)) {
                return reconstructPath(current);
            }

            for (Node neighbor : graph.get(current.name)) {
                double tentativeGCost = current.gCost + distance(current.name, neighbor.name);

                if (tentativeGCost < neighbor.gCost) {
                    neighbor.parent = current;
                    neighbor.gCost = tentativeGCost;
                    neighbor.hCost = heuristic.get(neighbor.name);
                    neighbor.fCost = neighbor.gCost + neighbor.hCost;

                    if (!allNodes.containsKey(neighbor.name)) {
                        openSet.add(neighbor);
                        allNodes.put(neighbor.name, neighbor);
                    }
                }
            }
        }

        return new ArrayList<>(); // Return empty path if no path found
    }

    private double distance(String from, String to) {
        // Implement the logic to calculate distance between two nodes
        return 1.0; // Placeholder value
    }

    private List<String> reconstructPath(Node current) {
        List<String> path = new ArrayList<>();
        while (current != null) {
            path.add(0, current.name);
            current = current.parent;
        }
        return path;
    }
}