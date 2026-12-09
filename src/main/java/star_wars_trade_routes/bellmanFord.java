package star_wars_trade_routes;

import java.util.Scanner;

public class bellmanFord {
    final static int INF = Integer.MAX_VALUE;

    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] graph = {
                {0, 10, INF, INF, 6, 5}, //Tatooine 0
                {10, 0, 2, -1, 4, INF}, //Coruscant 1
                {INF, 2, 0, INF, 3, 9}, //Dagobah 2
                {INF, -1, INF, 0, 8, INF}, //Endor 3
                {6, 4, 3, 8, 0, INF}, //Naboo 4
                {5, INF, 9, INF, INF, 0} //Hoth 5
        };

        System.out.print("Enter index of a planet to start on: ");
        int start = scanner.nextInt();
        System.out.println();
        System.out.print("Enter index of planet to end on: ");
        int end = scanner.nextInt();

        int[][] fwGraph = fwGraph(start, end, graph);
        printFW(fwGraph);

        int minDistance = getDistance(fwGraph, start, end);

        System.out.println("Distance: " + minDistance);

    }

    public static void printFW(int[][] dist) {
        int V = dist.length;
        System.out.println("Shortest distances between all pairs: ");

        for (int[] ints : dist) {
            for (int j = 0; j < V; j++) {
                if (ints[j] == INF)
                    System.out.print("INF");
                else
                    System.out.print(" " + ints[j] + " ");
            }
            System.out.println();
        }
    }

    public static int getDistance(int[][] fwGraph, int start, int end) {
        return fwGraph[start][end];
    }

    public static int[][] fwGraph(int start, int end, int[][] graph) {//? V = number of nodes
        int V = graph.length;
        int[][] dist = new int[V][V];

        for(int i = 0; i < V; i++) {
            System.arraycopy(graph[i], 0, dist[i], 0, V);
        }
        System.out.println("Route: ");
        //*Floyd Warshall Algorithm: use for solving a weight matrix by returning the smallest-distance matrix
        for (int k = 0; k < V; k++) {
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < V; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        long sum = (long) dist[i][k] + dist[k][j];
                        if (sum < dist[i][j]) {
                            dist[i][j] = (int) sum;
                        }
                    }
                }
            }
        }

        return dist;

    }
}
