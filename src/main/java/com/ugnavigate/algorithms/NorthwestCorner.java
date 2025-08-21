package com.ugnavigate.algorithms;

import java.util.ArrayList;
import java.util.List;

public class NorthwestCorner {

    public List<int[]> calculateInitialSolution(int[][] costMatrix, int[] supply, int[] demand) {
        int totalSupply = 0;
        int totalDemand = 0;
        for (int s : supply) totalSupply += s;
        for (int d : demand) totalDemand += d;

        if (totalSupply != totalDemand) {
            throw new IllegalArgumentException("Total supply must equal total demand.");
        }

        int rows = supply.length;
        int cols = demand.length;
        List<int[]> allocation = new ArrayList<>();

        int i = 0, j = 0;
        while (i < rows && j < cols) {
            int allocated = Math.min(supply[i], demand[j]);
            allocation.add(new int[]{i, j, allocated});

            supply[i] -= allocated;
            demand[j] -= allocated;

            if (supply[i] == 0) {
                i++;
            }
            if (demand[j] == 0) {
                j++;
            }
        }

        return allocation;
    }
}