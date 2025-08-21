package com.ugnavigate.algorithms;

import java.util.Arrays;

public class FloydWarshall {
    private final int INF = Integer.MAX_VALUE;
    private int[][] distance;
    private int[][] next;

    public FloydWarshall(int numberOfVertices) {
        distance = new int[numberOfVertices][numberOfVertices];
        next = new int[numberOfVertices][numberOfVertices];

        for (int i = 0; i < numberOfVertices; i++) {
            Arrays.fill(distance[i], INF);
            for (int j = 0; j < numberOfVertices; j++) {
                if (i == j) {
                    distance[i][j] = 0;
                }
                next[i][j] = j;
            }
        }
    }

    public void addEdge(int u, int v, int weight) {
        distance[u][v] = weight;
        next[u][v] = v;
    }

    public void computeShortestPaths() {
        int numberOfVertices = distance.length;

        for (int k = 0; k < numberOfVertices; k++) {
            for (int i = 0; i < numberOfVertices; i++) {
                for (int j = 0; j < numberOfVertices; j++) {
                    if (distance[i][k] != INF && distance[k][j] != INF) {
                        if (distance[i][j] > distance[i][k] + distance[k][j]) {
                            distance[i][j] = distance[i][k] + distance[k][j];
                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }
    }

    public int getShortestDistance(int u, int v) {
        return distance[u][v];
    }

    public int[] getPath(int u, int v) {
        if (next[u][v] == v) {
            return new int[]{u, v};
        }
        if (next[u][v] == INF) {
            return new int[0]; // No path
        }

        int[] path = new int[distance[u][v]];
        int index = 0;
        while (u != v) {
            path[index++] = u;
            u = next[u][v];
        }
        path[index] = v;

        return Arrays.copyOf(path, index + 1);
    }
}