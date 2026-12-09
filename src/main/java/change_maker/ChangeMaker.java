package change_maker;

import java.util.HashMap;
import java.util.Map;

public class ChangeMaker {
    static void main() {
        int[] denominations = {25, 10, 5, 1};
        int amount = 48;
        Map<Integer, Integer> result = getChange(denominations, amount);

        System.out.println("Change for " + amount + " cents: ");
        for(Map.Entry<Integer, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " cent(s): " + entry.getValue());
        }
    }

    public static Map<Integer, Integer> getChange(int[] coins, int amount) {
        Map<Integer, Integer> change = new HashMap<>();

        for(int coin : coins) {

            if(amount >= coin) {
                change.put(coin, amount / coin);
                amount %= coin;
            }
        }
        return change;
    }
}
