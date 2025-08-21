package com.ugnavigate.algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CriticalPath {

    private final Map<String, List<Task>> adjacencyList = new HashMap<>();
    private final Map<String, Integer> earliestStart = new HashMap<>();
    private final Map<String, Integer> latestStart = new HashMap<>();
    private final Map<String, Integer> duration = new HashMap<>();

    public void addTask(String taskName, int duration, List<String> dependencies) {
        this.duration.put(taskName, duration);
        this.earliestStart.put(taskName, 0);
        this.latestStart.put(taskName, Integer.MAX_VALUE);
        adjacencyList.put(taskName, new ArrayList<>());

        for (String dependency : dependencies) {
            adjacencyList.get(dependency).add(new Task(taskName, duration));
        }
    }

    public void calculateEarliestStart() {
        for (String task : adjacencyList.keySet()) {
            for (Task dependentTask : adjacencyList.get(task)) {
                int startTime = earliestStart.get(task) + duration.get(task);
                earliestStart.put(dependentTask.name, Math.max(earliestStart.get(dependentTask.name), startTime));
            }
        }
    }

    public void calculateLatestStart(String projectEndTask) {
        latestStart.put(projectEndTask, earliestStart.get(projectEndTask));

        for (String task : adjacencyList.keySet()) {
            for (Task dependentTask : adjacencyList.get(task)) {
                int endTime = latestStart.get(dependentTask.name) - duration.get(dependentTask.name);
                latestStart.put(task, Math.min(latestStart.get(task), endTime));
            }
        }
    }

    public List<String> getCriticalPath() {
        List<String> criticalPath = new ArrayList<>();
        for (String task : adjacencyList.keySet()) {
            if (earliestStart.get(task).equals(latestStart.get(task))) {
                criticalPath.add(task);
            }
        }
        return criticalPath;
    }

    private static class Task {
        String name;
        int duration;

        Task(String name, int duration) {
            this.name = name;
            this.duration = duration;
        }
    }
}