package flight_network;

public class FloydWarshall {

    public static void floydWarshall(int[][] graph) {
        int V = graph.length;
        final int INF = Integer.MAX_VALUE;

        for (int k = 0; k < V; k++)
            for (int i = 0; i < V; i++)
                for (int j = 0; j < V; j++)
                    if (graph[i][k] != INF && graph[k][j] != INF)
                        graph[i][j] = Math.min(graph[i][j], graph[i][k] + graph[k][j]);
    }
}
