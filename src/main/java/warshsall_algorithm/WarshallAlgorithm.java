package warshsall_algorithm;

import java.util.Arrays;

public class WarshallAlgorithm {
    static void main() {
        int[][] adjacencyMatrix = {
                {0, 0, 1, 0, 0, 0}, //A
                {1, 0, 0, 0, 0, 0}, //B
                {0, 0, 0, 0, 1, 0}, //C
                {1, 1, 0, 0, 0, 1}, //D
                {1, 0, 1, 1, 0, 0}, //E
                {0, 0, 0, 0, 0, 0}  //F
        };

        warshall(adjacencyMatrix, 6);
    }

    public static void warshall(int[][] graph, int n) {
        int[][] reach = new int[n][n];

        /* for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                reach[i][j] = graph[i][j];
            }
        } */

        reach = graph.clone();

        //? Warshall's algorithm

        for(int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    reach[i][j] = reach[i][j] | (reach[i][k] & reach[k][j]); //? '|' is binary or, meaning 0001 | 0010 = 0011. '&' is binary and, meaning 0001 & 0010 = 0000.
                }//innermost
            }//middle
        }//outer

        System.out.println("Transitive closure matrix: ");
        for(int[] row : reach) {
            System.out.println(Arrays.toString(row));
        }
    }//warshall method
}
