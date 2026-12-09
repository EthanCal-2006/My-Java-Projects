package graphs_assignment;

public class GraphsMainRunner {
    public static void main(String[] args) {

        int INF = Integer.MAX_VALUE;

        int[][] graph = {
                {0,    3,   INF, INF, 1},
                {INF,  0,   6,   INF, 3},
                {INF, INF,  0,   8,   INF},
                {4,   INF,  5,   0,   INF},
                {INF,  8,   2,   2,   0}
        };//!graph here is different in halo

        //? NOTE: The algorithms for this assignment require you find the
        //? Most efficient closed cycle with a length of 5 (number of nodes)
        double minCost = GraphCycle.minCycleCost(graph);
        String path = GraphCycle.minCyclePath(graph);

        System.out.println("Minimum cycle cost: " + minCost);
        System.out.println("Optimal path: " + path);
    }
}
