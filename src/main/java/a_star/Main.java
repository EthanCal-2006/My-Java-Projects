package a_star;

public class Main {
    static void main() {
        AStar aStar = new AStar(5, 5, 0, 0, 4, 4,
                new int[][]{
                        {1, 1}, {2, 1}, {4, 3}, {3, 3}, {2, 3}, {1, 4}
                });

        aStar.display();
        aStar.process();
        aStar.displaySolution();
    }
}
