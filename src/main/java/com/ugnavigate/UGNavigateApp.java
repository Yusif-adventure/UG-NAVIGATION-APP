package com.ugnavigate;

import javax.swing.*;
import java.awt.*;
import java.io.FileReader;
import java.util.List;
import com.google.gson.Gson;
import java.util.Map;

public class UGNavigateApp {
    public static void main(String[] args) {
        // Set a modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("UG Navigate");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(650, 450);
            frame.setLayout(new BorderLayout(10, 10));

            JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JLabel welcomeLabel = new JLabel("Welcome to UG Navigate!", SwingConstants.CENTER);
            welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            mainPanel.add(welcomeLabel, BorderLayout.NORTH);

            JPanel inputPanel = new JPanel();
            inputPanel.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(8, 8, 8, 8);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // Load campus_map.json first to get locations
            CampusMapData campusMap = null;
            try {
                campusMap = new Gson().fromJson(new FileReader("build/resources/main/campus_map.json"),
                        CampusMapData.class);
            } catch (Exception ex) {
                // We'll handle error below
            }
            String[] locationNames = new String[0];
            if (campusMap != null && campusMap.locations != null) {
                locationNames = campusMap.locations.stream().map(loc -> loc.name).toArray(String[]::new);
            }

            JLabel startLabel = new JLabel("Start Location:");
            startLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
            JComboBox<String> startCombo = new JComboBox<>(locationNames);
            startCombo.setFont(new Font("Segoe UI", Font.PLAIN, 17));
            JLabel endLabel = new JLabel("End Location:");
            endLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
            JComboBox<String> endCombo = new JComboBox<>(locationNames);
            endCombo.setFont(new Font("Segoe UI", Font.PLAIN, 17));
            JButton findRouteButton = new JButton("Find Route");
            findRouteButton.setFont(new Font("Segoe UI", Font.BOLD, 17));
            JButton clearButton = new JButton("Clear");
            clearButton.setFont(new Font("Segoe UI", Font.PLAIN, 17));

            gbc.gridx = 0;
            gbc.gridy = 0;
            inputPanel.add(startLabel, gbc);
            gbc.gridx = 1;
            gbc.gridy = 0;
            inputPanel.add(startCombo, gbc);
            gbc.gridx = 0;
            gbc.gridy = 1;
            inputPanel.add(endLabel, gbc);
            gbc.gridx = 1;
            gbc.gridy = 1;
            inputPanel.add(endCombo, gbc);
            gbc.gridx = 0;
            gbc.gridy = 2;
            inputPanel.add(findRouteButton, gbc);
            gbc.gridx = 1;
            gbc.gridy = 2;
            inputPanel.add(clearButton, gbc);

            mainPanel.add(inputPanel, BorderLayout.CENTER);

            // Stylish result area
            JTextArea resultArea = new JTextArea(6, 40);
            resultArea.setFont(new Font("Fira Mono", Font.PLAIN, 17));
            resultArea.setEditable(false);
            resultArea.setLineWrap(true);
            resultArea.setWrapStyleWord(true);
            resultArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)));
            JScrollPane scrollPane = new JScrollPane(resultArea);
            mainPanel.add(scrollPane, BorderLayout.SOUTH);

            frame.add(mainPanel, BorderLayout.CENTER);

            CampusMapData finalCampusMap = campusMap;
            findRouteButton.addActionListener(e -> {
                String startLocation = (String) startCombo.getSelectedItem();
                String endLocation = (String) endCombo.getSelectedItem();
                if (finalCampusMap == null) {
                    resultArea.setForeground(Color.RED);
                    resultArea.setText("Campus map data not loaded.");
                    return;
                }
                java.util.Queue<PathNode> queue = new java.util.LinkedList<>();
                java.util.Set<String> visited = new java.util.HashSet<>();
                queue.add(new PathNode(startLocation, null, 0, 0));
                visited.add(startLocation.toLowerCase());
                java.util.Map<String, java.util.List<RouteData>> graph = new java.util.HashMap<>();
                for (RouteData route : finalCampusMap.routes) {
                    // Add original direction
                    graph.computeIfAbsent(route.from, k -> new java.util.ArrayList<>()).add(route);
                    // Add reverse direction
                    RouteData reverse = new RouteData();
                    reverse.from = route.to;
                    reverse.to = route.from;
                    reverse.distance = route.distance;
                    reverse.estimated_time = route.estimated_time;
                    graph.computeIfAbsent(reverse.from, k -> new java.util.ArrayList<>()).add(reverse);
                }
                PathNode found = null;
                while (!queue.isEmpty()) {
                    PathNode current = queue.poll();
                    if (current.location.equalsIgnoreCase(endLocation)) {
                        found = current;
                        break;
                    }
                    java.util.List<RouteData> neighbors = graph.getOrDefault(current.location,
                            java.util.Collections.emptyList());
                    for (RouteData route : neighbors) {
                        if (!visited.contains(route.to.toLowerCase())) {
                            queue.add(new PathNode(route.to, current, current.totalDistance + route.distance,
                                    current.totalTime + route.estimated_time));
                            visited.add(route.to.toLowerCase());
                        }
                    }
                }
                if (found != null) {
                    java.util.List<String> path = new java.util.ArrayList<>();
                    PathNode node = found;
                    while (node != null) {
                        path.add(0, node.location);
                        node = node.prev;
                    }
                    resultArea.setForeground(new Color(0, 128, 0)); // green
                    resultArea.setText("Route: " + String.join(" -> ", path) + "\n" +
                            "Total Distance: " + found.totalDistance + " km\n" +
                            "Total Estimated Time: " + found.totalTime + " min");
                } else {
                    resultArea.setForeground(Color.RED);
                    resultArea.setText("No route found between " + startLocation + " and " + endLocation + ".");
                }
            });

            clearButton.addActionListener(e -> {
                startCombo.setSelectedIndex(0);
                endCombo.setSelectedIndex(0);
                resultArea.setText("");
                resultArea.setForeground(Color.BLACK);
            });

            // If loading failed, show error
            if (campusMap == null) {
                resultArea.setForeground(Color.RED);
                resultArea.setText("Error loading campus_map.json. Please check the file.");
            }

            frame.setVisible(true);
        });
    }
}

// Helper classes for JSON parsing and pathfinding
class CampusMapData {
    List<LocationData> locations;
    List<RouteData> routes;
}

class LocationData {
    String name;
    Map<String, Double> coordinates;
}

class RouteData {
    String from;
    String to;
    double distance;
    double estimated_time;
}

class PathNode {
    String location;
    PathNode prev;
    double totalDistance;
    double totalTime;

    PathNode(String location, PathNode prev, double totalDistance, double totalTime) {
        this.location = location;
        this.prev = prev;
        this.totalDistance = totalDistance;
        this.totalTime = totalTime;
    }
}
