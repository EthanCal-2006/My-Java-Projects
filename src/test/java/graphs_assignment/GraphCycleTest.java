package graphs_assignment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GraphCycleTest {

    private static final int INF = Integer.MAX_VALUE;

    @Test
    public void testOriginalGraphCost() {
        int[][] graph = {
                {0,    3,   INF, INF, 1},
                {INF,  0,   6,   INF, 3},
                {INF, INF,  0,   8,   INF},
                {4,   INF,  5,   0,   INF},
                {INF,  8,   2,   2,   0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(20.0, cost, 0.001, "Expected minimum cycle cost of 20");
    }

    @Test
    public void testOriginalGraphPath() {
        int[][] graph = {
                {0,    3,   INF, INF, 1},
                {INF,  0,   6,   INF, 3},
                {INF, INF,  0,   8,   INF},
                {4,   INF,  5,   0,   INF},
                {INF,  8,   2,   2,   0}
        };

        String path = GraphCycle.minCyclePath(graph);
        // The optimal path should be A -> E -> D -> C -> B -> A (cost = 1+2+5+6+3 = 17)
        assertNotNull(path);
        assertTrue(path.startsWith("A"));
        assertTrue(path.endsWith("A"));
        assertTrue(path.contains("->"));
    }

    @Test
    public void testThreeNodeComplete() {
        int[][] graph = {
                {0, 1, 2},
                {2, 0, 1},
                {1, 2, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(3.0, cost, 0.001, "Expected minimum cycle cost of 3");
    }

    @Test
    public void testThreeNodePath() {
        int[][] graph = {
                {0, 1, 2},
                {2, 0, 1},
                {1, 2, 0}
        };

        String path = GraphCycle.minCyclePath(graph);
        assertTrue(path.matches("[A-C]( -> [A-C]){3}"),
                "Path should have correct format for 3 nodes");
    }

    @Test
    public void testSymmetricFourNode() {
        int[][] graph = {
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(80.0, cost, 0.001, "Expected minimum cycle cost of 80");
    }

    @Test
    public void testSinglePathGraph() {
        int[][] graph = {
                {0,    5,   INF, INF},
                {INF,  0,   3,   INF},
                {INF, INF,  0,   7},
                {2,   INF, INF,  0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(17.0, cost, 0.001, "Expected only possible cycle cost");
    }

    @Test
    public void testTwoNodeGraph() {
        int[][] graph = {
                {0, 5},
                {3, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(8.0, cost, 0.001, "Expected cycle cost of 8");
    }

    @Test
    public void testUniformWeights() {
        int[][] graph = {
                {0, 1, 1, 1},
                {1, 0, 1, 1},
                {1, 1, 0, 1},
                {1, 1, 1, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertEquals(4.0, cost, 0.001, "All paths have equal cost");
    }

    @Test
    public void testPathContainsAllNodes() {
        int[][] graph = {
                {0, 2, 9, 10},
                {1, 0, 6, 4},
                {15, 7, 0, 8},
                {6, 3, 12, 0}
        };

        String path = GraphCycle.minCyclePath(graph);

        // Count occurrences of each node
        int countA = countOccurrences(path, 'A');
        int countB = countOccurrences(path, 'B');
        int countC = countOccurrences(path, 'C');
        int countD = countOccurrences(path, 'D');

        assertEquals(2, countA, "Node A should appear twice (start and end)");
        assertEquals(1, countB, "Node B should appear once");
        assertEquals(1, countC, "Node C should appear once");
        assertEquals(1, countD, "Node D should appear once");
    }

    @Test
    public void testGraphWithZeroDiagonal() {
        int[][] graph = {
                {0, 4, INF, INF, 10},
                {INF, 0, 5, INF, INF},
                {INF, INF, 0, 3, INF},
                {INF, 2, INF, 0, 1},
                {7, INF, INF, INF, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        assertTrue(cost > 0, "Cost should be positive");
        assertTrue(cost < INF, "Should find a valid cycle");
    }

    @Test
    public void testCostPathConsistency() {
        int[][] graph = {
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        };

        double cost = GraphCycle.minCycleCost(graph);
        String path = GraphCycle.minCyclePath(graph);

        // Manually verify the path cost matches
        double manualCost = calculatePathCost(path, graph);
        assertEquals(cost, manualCost, 0.001,
                "Cost from minCycleCost should match the actual path cost");
    }

    // Helper method to count character occurrences
    private int countOccurrences(String str, char ch) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == ch) count++;
        }
        return count;
    }

    // Helper method to calculate cost of a given path
    private double calculatePathCost(String path, int[][] graph) {
        String[] nodes = path.split(" -> ");
        double totalCost = 0;

        for (int i = 0; i < nodes.length - 1; i++) {
            int from = nodes[i].charAt(0) - 'A';
            int to = nodes[i + 1].charAt(0) - 'A';
            totalCost += graph[from][to];
        }

        return totalCost;
    }
}
