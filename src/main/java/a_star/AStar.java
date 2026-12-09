package a_star;

import java.util.Comparator;
import java.util.PriorityQueue;

public class AStar {

    public static final int DIAGONAL_COST = 14;
    public static final int VERT_HORIZ_COST = 10;

    private Cell[][] grid;

    private PriorityQueue<Cell> openCells;
    private boolean[][] closedCells; //* cells we've explored

    private int startX, startY;
    private int endX, endY;

    public AStar(int width, int height, int startX, int startY, int endX, int endY, int[][] blocks) {
        grid = new Cell[width][height];
        closedCells = new boolean[width][height];
        openCells = new PriorityQueue<Cell>(Comparator.comparingInt((Cell c) -> c.finalCost));

        startCell(startX, startY);
        endCell(endX, endY);

        for(int i = 0; i < grid.length; i++) {//* x-coord
            for(int j = 0; j < grid[i].length; j++) {//* y-coord
                grid[i][j] = new Cell(i, j);
                grid[i][j].hCost = Math.abs(i - j) + Math.abs(j - i);
                grid[i][j].solution = false;
            }
        }

        grid[startX][startY].finalCost = 0;

        for(int i = 0; i < blocks.length; i++) {
            addBlockOnCell(blocks[i][0], blocks[i][1]);
        }
    }//? AStar Constructor

    public void addBlockOnCell(int x, int y) {
        grid[x][y] = null;
    }

    public void startCell(int x, int y) {
        startX = x;
        startY = y;
    }

    public void endCell(int x, int y) {
        endX = x;
        endY = y;
    }

    public void updateCostIfNeeded(Cell current, Cell t, int cost, int vertHorizCost) {
        if(t == null || closedCells[t.x][t.y]) {
            return; //? brake
        }

        int tFinalCost = t.hCost + cost;
        boolean isOpen = openCells.contains(t);

        if (!isOpen || tFinalCost < t.finalCost) {
            t.finalCost = tFinalCost;
            t.parentCell = current;

            if(!isOpen) {
                openCells.add(t);
            }
        }
    }

    public void process() {
        openCells.add(grid[startX][startY]);
        Cell current;

        while(true){
            current = openCells.poll();
            if(current == null) {
                break;
            }
            closedCells[current.x][current.y] = true;

            if (current.equals(grid[endX][endY])) {
                return;
            }

            Cell t;

            //! first outer if
            if (current.x - 1 >= 0) {
                t = grid[current.x - 1][current.y];
                updateCostIfNeeded(current, t, current.finalCost, VERT_HORIZ_COST);

                if(current.y - 1 >= 0) {
                    t = grid[current.x - 1][current.y - 1];
                    updateCostIfNeeded(current, t, current.finalCost, DIAGONAL_COST);
                }

                if(current.y + 1 < grid[0].length) {
                    t = grid[current.x - 1][current.y - 1];
                    updateCostIfNeeded(current, t, current.finalCost, DIAGONAL_COST);
                }
            }//! outer if

            if(current.y - 1 >= 0) {
                t = grid[current.x][current.y - 1];
                updateCostIfNeeded(current, t, current.finalCost, VERT_HORIZ_COST);
            }

            if(current.y + 1 < grid[0].length) {
                t = grid[current.x][current.y + 1];
                updateCostIfNeeded(current, t, current.finalCost, VERT_HORIZ_COST);
            }

            //! second outer if
            if (current.x + 1 <grid.length) {
                t = grid[current.x + 1][current.y];
                updateCostIfNeeded(current, t, current.finalCost, VERT_HORIZ_COST);

                if(current.y - 1 >= 0) {
                    t = grid[current.x - 1][current.y - 1];
                    updateCostIfNeeded(current, t, current.finalCost, DIAGONAL_COST);
                }

                if(current.y + 1 < grid[0].length) {
                    t = grid[current.x - 1][current.y + 1];
                    updateCostIfNeeded(current, t, current.finalCost, DIAGONAL_COST);
                }
            }//! outer if
        }
    }

    public void display() {
        System.out.println("Grid: ");
        for (int  i= 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(i == startX && j == startY) {
                    System.out.print("SO ");
                }
                else if(i == endX && j == endY) {
                    System.out.print("DE ");
                }
                else if(grid[i][j] != null) {
                    System.out.printf("%-3d", 0);
                }
                else {
                    System.out.print("BL ");
                }

            }
            System.out.println();
        }
    }

    public void displaySolution() {
        System.out.println("Solution: ");

        if(closedCells[endX][endY]){
            System.out.print("PATH: ");
            Cell current = grid[endX][endY];
            System.out.println(current);

            grid[current.x][current.y].solution = true;

            while(current.parentCell != null) {
                System.out.print( " -> " + current.parentCell);
                grid[current.parentCell.x][current.parentCell.y].solution = true;
                current = current.parentCell;
            }
            System.out.println();
            System.out.println();
        }
        else{
            System.out.println("No possible solution");
        }
    }
}
