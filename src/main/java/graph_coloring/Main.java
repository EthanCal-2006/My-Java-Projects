package graph_coloring;

import java.util.Arrays;

public class Main {

    static void main() {
        int[][] graph = {
                {0, 1, 1, 1, 0, 0},
                {1, 0, 1, 0, 0, 0},
                {1, 1, 0, 1, 0, 1},
                {1, 0, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0},
                {0, 0, 1, 0, 0, 0}
        };
        int[] result = greedyColoring(graph);
        int minColors = findMinColors(result);
        System.out.println("Vertex colors: " + Arrays.toString(result));
        System.out.println("Min number of colors used: " + minColors);
    }

    public static int findMinColors(int[] colors) {
        int maxColor = 0;
        for(int color: colors) {
            if(color > maxColor) {
                maxColor = color;
            }
        }
        return maxColor + 1;
    }

    public static int[] greedyColoring(int[][] graph) {

        int numVertices = graph.length;
        int[] colors = new int[numVertices];
        Arrays.fill(colors, -1); //? -1 is uncolored

        colors[0] = 0;

        for(int u = 1; u < numVertices; u++) {
            boolean[] availableColors = new boolean[numVertices]; //? tracking available colors
            Arrays.fill(availableColors, true);

            for(int v = 0; v < numVertices; v++) {//? checks adjacent vertices
                if(graph[u][v] == 1 && colors[v] != -1) {//? check if an adjacency exists and if vertex v is colored
                    availableColors[colors[v]] = false;
                }
            }

            for(int c = 0; c < numVertices; c++) {//? assigns smallest available color to the vertex
                if(availableColors[c]) {
                    colors[u] = c;
                    break;
                }
            }
        }

        return colors;
    }
}
