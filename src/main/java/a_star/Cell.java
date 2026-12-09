package a_star;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
public class Cell {
    public int x, y; //*coordinates of the cell
    public Cell parentCell;
    public int hCost;
    public int finalCost;
    public boolean solution; //* if cell is part of the solution path

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Cell { + y= " + y + ", x= " + x + "}";
    }
}
