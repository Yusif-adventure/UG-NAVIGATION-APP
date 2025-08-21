package com.ugnavigate.service;

import java.util.HashMap;
import java.util.Map;

public class TrafficService {
    private Map<String, Integer> trafficConditions;

    public TrafficService() {
        trafficConditions = new HashMap<>();
        initializeTrafficConditions();
    }

    private void initializeTrafficConditions() {
        // Example traffic conditions (location -> traffic level)
        trafficConditions.put("Main Gate", 2); // Moderate traffic
        trafficConditions.put("Library", 1); // Light traffic
        trafficConditions.put("Science Block", 3); // Heavy traffic
        trafficConditions.put("Business School", 2); // Moderate traffic
        trafficConditions.put("Hostel Area", 1); // Light traffic
    }

    public int getTrafficLevel(String location) {
        return trafficConditions.getOrDefault(location, 0); // 0 indicates no traffic data
    }

    public void updateTrafficCondition(String location, int level) {
        trafficConditions.put(location, level);
    }

    public Map<String, Integer> getAllTrafficConditions() {
        return new HashMap<>(trafficConditions);
    }
}