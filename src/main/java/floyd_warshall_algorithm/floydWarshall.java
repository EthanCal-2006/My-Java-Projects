package floyd_warshall_algorithm;

import static java.util.Collections.min;

public class floydWarshall {

    final static int INF = Integer.MAX_VALUE;

    public static void printSolution(int[][] dist) {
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

    public static int[][] floydWarshall(int[][] graph) {//? V = number of nodes
        int V = graph.length;
        int[][] dist = new int[V][V];

        for(int i = 0; i < V; i++) {
            System.arraycopy(graph[i], 0, dist[i], 0, V);
        }

        //*Floyd Warshall Algorithm: use for solving a weight matrix by returning the smallest-distance matrix
        for (int k = 0; k < V; k++) {
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < V; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF)
                        dist[i][j] = Math.min(
                                dist[i][j], dist[i][k] + dist[k][j]
                        );
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Test Graph 1
        int[][] graph1 = {
                {0, 1, 3, INF},
                {1, 0, 5, 2},
                {3, 5, 0, 1},
                {INF, 2, 1, 0}
        };
        // Test Graph 2
        int[][] graph = {
                {0, 3, INF, 4, INF, INF, INF, INF, INF},    // A
                {3, 0, INF, INF, INF, INF, 4, 2, INF},      // B
                {INF, INF, 0, INF, INF, INF, INF, INF, 8},  // C
                {4, INF, INF, 0, INF, 2, INF, INF, INF},    // J
                {INF, INF, INF, INF, 0, INF, 8, 1, INF},    // L
                {INF, INF, INF, 2, INF, 0, INF, 6, 1},      // Q
                {INF, 4, INF, INF, 8, INF, 0, INF, INF},    // R
                {INF, 2, INF, INF, 1, 6, INF, 0, INF},      // V
                {INF, INF, 8, INF, INF, 1, INF, INF, 0}     // Z
        };

        int[][] result = floydWarshall(graph);
        printSolution(result);

        int[][] result2 = floydWarshall(graph1);
        printSolution(result2);
    }
}
