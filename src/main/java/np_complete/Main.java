package np_complete;

import java.util.Arrays;

public class Main {

    static int schedulingConflicts = 0;

    static void main() {
        int[][] A = {
                {0, 1, 1, 0, 1, 0, 0},
                {1, 0, 1, 1, 0, 1, 0},
                {1, 1, 0, 1, 0, 1, 1},
                {0, 1, 1, 0, 0, 1, 1},
                {1, 0, 0, 0, 0, 1, 1},
                {0, 1, 1, 1, 1, 0, 0},
                {0, 0, 1, 1, 1, 0, 0}
        };
        int[] result = greedySlotting(A);//? using graph coloring to solve for minimum number of time slots needed, where each vertex is a class, and each different color is a different time slot
        int minTimeSlots = findMinTimeSlots(result);
        System.out.println("Number of original scheduling conflicts: " + schedulingConflicts);
        System.out.println("Min number of time slots used: " + minTimeSlots);
        System.out.println("Number of remaining scheduling conflicts: " + countSchedulingConflicts(A, result));
    }

    public static int findMinTimeSlots(int[] timeSlots) {
        int maxTimeSlots = -1;
        for (int timeSlot : timeSlots) {
            if (timeSlot > maxTimeSlots) {
                maxTimeSlots = timeSlot;
            }
        }
        return maxTimeSlots + 1; //? convert 0-base to 1-base
    }

    public static int countSchedulingConflicts(int[][] graph, int[] timeSlots) {
        int conflicts = 0;

        for (int i = 0; i < graph.length; i++) {
            for (int j = i + 1; j < graph.length; j++) {
                if (graph[i][j] == 1 && timeSlots[i] == timeSlots[j]) {
                    conflicts++;
                }
            }
        }
        return conflicts;
    }


    public static int[] greedySlotting(int[][] graph) {

        int numVertices = graph.length;
        int[] timeSlots = new int[numVertices];
        Arrays.fill(timeSlots, -1); //? -1 is uncolored

        timeSlots[0] = 0;

        for(int u = 1; u < numVertices; u++) {
            boolean[] availableTimeSlots = new boolean[numVertices]; //? tracking available time slots
            Arrays.fill(availableTimeSlots, true);

            for(int v = 0; v < numVertices; v++) {//? checks adjacent vertices
                if(graph[u][v] == 1 && timeSlots[v] != -1) {//? check if an adjacency exists and if vertex v is already assigned a time slot
                    availableTimeSlots[timeSlots[v]] = false;
                    schedulingConflicts++;
                }
            }

            for(int c = 0; c < numVertices; c++) {//? assigns smallest available time slot to the vertex
                if(availableTimeSlots[c]) {
                    timeSlots[u] = c;
                    break;
                }
            }
        }

        return timeSlots;
    }
}
