package flight_network;


import static flight_network.AStar.aStar;
import static flight_network.FloydWarshall.floydWarshall;

public class MainRunner {
    public static void main(String[] args) {
        FlightNetwork network = new FlightNetwork(5);
        addCitiesToNetwork(network);
        floydWarshall(network.getGraph());
        aStar(network.getCities(), "Chicago", "Dallas", network.getGraph());
    }

    private static void addCitiesToNetwork(FlightNetwork network) {
        network.addCity("New York", 0);
        network.addCity("Los Angeles", 1);
        network.addCity("Chicago", 2);
        network.addCity("Dallas", 3);
        network.addCity("Miami", 4);

        network.addFlight("New York", "Chicago", 150);
        network.addFlight("Chicago", "Los Angeles", 200);
        network.addFlight("New York", "Miami", 250);
        network.addFlight("Miami", "Dallas", 180);
        network.addFlight("Dallas", "Los Angeles", 170);
    }
}
