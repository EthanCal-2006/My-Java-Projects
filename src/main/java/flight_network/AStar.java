package flight_network;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;

public class AStar {

    /**
     * A* Algorithm for finding the cheapest route between two cities in a flight network.
     * Uses a heuristic approach to prioritize exploring nodes with the lowest estimated cost.
     *
     * @param cities    Map containing city names as keys and City objects as values.
     * @param startCity The name of the starting city.
     * @param goalCity  The name of the destination city.
     * @param graph     Adjacency matrix representing flight costs between cities.
     */
    public static void aStar(Map<String, City> cities, String startCity, String goalCity, int[][] graph) {
        // Retrieve the index of the start and goal cities from the map
        int start = cities.get(startCity).getIndex();
        int goal = cities.get(goalCity).getIndex();

        // Define an infinite cost for unreachable nodes
        final int INF = Integer.MAX_VALUE;

        // Priority queue (min-heap) sorted by the estimated total cost (g(n) + h(n))
        PriorityQueue<int[]> openSet = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        // Add the starting city to the priority queue with an initial cost of 0
        openSet.add(new int[]{start, 0});

        // gScore array keeps track of the shortest known path cost from start to each city
        int[] gScore = new int[graph.length];
        Arrays.fill(gScore, INF); // Initialize all scores to infinity (unreachable)
        gScore[start] = 0; // Cost to reach the start city is zero

        // A* search loop
        while (!openSet.isEmpty()) {
            // Extract the city with the lowest estimated cost from the priority queue
            int[] current = openSet.poll();
            int currentNode = current[0];  // The city being processed
            int currentCost = current[1];  // Cost to reach this city

            // If the goal city is reached, print the total cost and exit
            if (currentNode == goal) {
                System.out.println("Cheapest route from " + startCity + " to " + goalCity + ": $" + currentCost);
                return;
            }

            // Explore all neighboring cities
            for (int neighbor = 0; neighbor < graph.length; neighbor++) {
                if (graph[currentNode][neighbor] != INF) { // Ensure the neighbor is reachable
                    int tentative_gScore = gScore[currentNode] + graph[currentNode][neighbor]; // Cost of path through currentNode

                    // If the new path to the neighbor is cheaper, update it
                    if (tentative_gScore < gScore[neighbor]) {
                        gScore[neighbor] = tentative_gScore; // Update gScore with the lower cost

                        // Heuristic estimation: Use the direct flight cost from neighbor to goal (if available)
                        int heuristic = graph[neighbor][goal];

                        // Add neighbor to the priority queue with updated total estimated cost
                        openSet.add(new int[]{neighbor, tentative_gScore + heuristic});
                    }//if
                }//outer if
            }//for
        }//while
        System.out.println("No route found between " + startCity + " and " + goalCity); // prints if no route found
    }//aStar
}
