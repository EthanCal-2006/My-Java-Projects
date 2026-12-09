package flight_network;

import java.util.*;

class FlightNetwork {
    //----------------------------------------------------------------------
    //  INSTANCE VARIABLES
    //----------------------------------------------------------------------
    static final int INF = 99999;
    private int[][] graph;
    private Map<String, City> cities;

    //----------------------------------------------------------------------
    // CONSTRUCTORS
    //----------------------------------------------------------------------
    public FlightNetwork(int numCities) {
        graph = new int[numCities][numCities];
        initGraph(numCities);
        cities = new HashMap<>();
    }

    //----------------------------------------------------------------------
    // HELPER METHODS
    //----------------------------------------------------------------------
    private void initGraph(int numCities) {
        for (int[] row : this.graph) Arrays.fill(row, INF);
        for (int i = 0; i < numCities; i++) this.graph[i][i] = 0;
    }

    public void addCity(String cityName, int index) {
        cities.put(cityName, new City(cityName, index));
    }

    public void addFlight(String cityA, String cityB, int cost) {
        int a = cities.get(cityA).getIndex();
        int b = cities.get(cityB).getIndex();
        graph[a][b] = cost;
        graph[b][a] = cost; // Assume bidirectional flights for easier logic
    }

    //----------------------------------------------------------------------
    // GETTERS & SETTERS
    //----------------------------------------------------------------------
    public int[][] getGraph() {
        return graph;
    }

    public Map<String, City> getCities() {
        return cities;
    }

}

