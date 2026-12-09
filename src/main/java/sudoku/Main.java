package sudoku;

import static sudoku.SudokuSolver.printGrid;
import static sudoku.SudokuSolver.solveSudoku;

public class Main {

    static void main() {
        int[][] sudokuGrid = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        System.out.println("Unsolved sudoku: ");
        printGrid(sudokuGrid);

        if(solveSudoku(sudokuGrid)) {
            System.out.println("Solved sudoku: ");
            printGrid(sudokuGrid);
        } else {
            System.out.println("No solution exists");
        }
    }



}
