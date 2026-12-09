package greedy_technique;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Item> items = new ArrayList<>();

        items.add(new Item(20, 70));
        items.add(new Item(30, 80));
        items.add(new Item(30, 80));
        items.add(new Item(40, 90));
        items.add(new Item(60, 110));
        items.add(new Item(60, 110));
        items.add(new Item(60, 110));
        items.add(new Item(70, 120));
        items.add(new Item(90, 200));
        items.add(new Item(90, 200));

        int capacity = 280;

        // ============================
        // 0/1 DP (Optimal)
        // ============================
        StepResult dpResult = KnapsackDP.solveWithSteps(items, capacity);

        System.out.println("DP Steps: " + dpResult.steps());
        System.out.printf("DP Solution: Max Value = %d",
                dpResult.value());
        System.out.println();

        // ============================
        // Greedy (Approximate)
        // ============================
        StepResult greedyResult = GreedyKnapsack.solveWithSteps(items, capacity);

        System.out.println("Greedy Steps: " + greedyResult.steps());
        System.out.printf("Greedy Solution: Max Value = %d",
                greedyResult.value());
    }
}
