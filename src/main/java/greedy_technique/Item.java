package greedy_technique;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {
    private int weight;
    private int value;
    private double bangForBuck;

    public Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
        this.bangForBuck = ((double)value) / ((double)weight);
    }



    public Item(Item item) {
        this.weight = item.getWeight();
        this.value = item.getValue();
        this.bangForBuck = item.getBangForBuck();
    }
}
