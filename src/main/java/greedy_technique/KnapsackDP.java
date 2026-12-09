package greedy_technique;

import java.util.ArrayList;
import java.util.List;

public class KnapsackDP {

    public static StepResult solveWithSteps(List<Item> items, int capacity) {

        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];
        int steps = 0;

        // DP table
        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            int wt = item.getWeight();
            int val = item.getValue();

            for (int w = 0; w <= capacity; w++) {
                steps++;
                if (wt <= w) {
                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - wt] + val);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        /*
        capacity ->
                    0    1    2    3    4    5
        items
        0         [ 0 |  0 |  0 |  0 |  0 |  0 ]

        1 (1,6)   [ 0 |  6 |  6 |  6 |  6 |  6 ]

        2 (2,10)  [ 0 |  6 | 10 | 16 | 16 | 16 ]

        3 (3,12)  [ 0 |  6 | 10 | 16 | 18 | 22 ]
        */

        // reconstruction
        List<Item> chosen = new ArrayList<>();
        int w = capacity;

        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {//* heavier item of the 2 was chosen
                Item it = items.get(i - 1);
                chosen.add(it);
                w -= it.getWeight();
            }
        }

        return new StepResult(dp[n][capacity], steps, chosen);
    }
}
