package graphs_assignment;

import java.util.*;

public class GraphCycle {

    private static List<Integer> bestPath = new ArrayList<>();
    private static double minCost = Double.MAX_VALUE; //* double so that integer calculating doesn't overflow
    private static double[][] distanceMatrix;

    // Method to compute minimum cycle cost
    public static double minCycleCost(int[][] graph) {
        int V = graph.length;
        distanceMatrix = new double[V][V];

        // Copy input matrix to distance matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                distanceMatrix[i][j] = graph[i][j];
            }
        }

        List<Integer> route = new ArrayList<>();
        route.add(0); // start from A (index 0)

        List<Integer> remaining = new ArrayList<>();
        for (int i = 1; i < V; i++) {
            remaining.add(i);
        }

        permute(route, remaining);
        return minCost;
    }

    private static void permute(List<Integer> current, List<Integer> remaining) {
        if (remaining.isEmpty()) {
            double cost = calculateTotalDistance(current);
            if (cost < minCost) {
                minCost = cost;
                bestPath = new ArrayList<>(current);
            }
            return;
        }

        for (int i = 0; i < remaining.size(); i++) {
            int next = remaining.remove(i);
            current.add(next);

            permute(current, remaining);

            current.removeLast();
            remaining.add(i, next);
        }
    }

    private static double calculateTotalDistance(List<Integer> route) {
        double dist = 0;
        for (int i = 0; i < route.size() - 1; i++) { //* route size - 1 since there is always 1 less edge than the number of nodes
            dist += distanceMatrix[route.get(i)][route.get(i + 1)]; //* Iteratively adding the cost of each edge
        }
        dist += distanceMatrix[route.get(route.size() - 1)][route.get(0)]; //* adds cost to return to point A
        return dist;
    }

    // Method to compute minimum cycle path
    public static String minCyclePath(int[][] graph) {
        bestPath.clear();
        minCost = Double.MAX_VALUE;

        minCycleCost(graph);

        if (bestPath.isEmpty()) {
            return "No valid cycle found";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bestPath.size(); i++) {
            sb.append((char) ('A' + bestPath.get(i)));
            if (i < bestPath.size() - 1) sb.append(" -> ");
        }
        sb.append(" -> ").append((char) ('A' + bestPath.get(0)));

        return sb.toString();
    }
}
