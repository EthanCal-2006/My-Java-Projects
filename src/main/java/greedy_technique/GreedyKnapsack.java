package greedy_technique;

import java.util.ArrayList;
import java.util.List;

public class GreedyKnapsack {

    public static StepResult solveWithSteps(List<Item> items, int capacity) {

        // 1. Copy the list
        List<Item> sorted = new ArrayList<>(items);

        // 2. Sort by bang-for-buck (value per weight), descending
        sorted.sort((a, b) -> {
            double ratioA = (double) a.getValue() / a.getWeight();
            double ratioB = (double) b.getValue() / b.getWeight();
            return Double.compare(ratioB, ratioA);  // descending
        });

        int steps = 0;
        int totalWeight = 0;
        int totalValue = 0;
        List<Item> chosen = new ArrayList<>();

        // 3. Pick items greedily by value/weight
        for (Item item : sorted) {
            steps++;

            if (totalWeight + item.getWeight() <= capacity) {
                chosen.add(item);
                totalWeight += item.getWeight();
                totalValue += item.getValue();
            }
        }

        return new StepResult(totalValue, steps, chosen);
    }

}
