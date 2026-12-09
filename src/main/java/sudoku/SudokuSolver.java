package sudoku;

public class SudokuSolver {

    private static boolean isValid(int[][] grid, int row, int col, int num) {

        //? check the row
        for(int j = 0; j < 9; j++) {
            if(grid[row][j] == num) {
                return false;
            }
        }
        //? check the column
        for(int i = 0; i < 9; i++) {
            if(grid[i][col] == num) {
                return false;
            }
        }
        //? check the 3x3 grid
        int startRow = 3 * (row/3);
        int startCol = 3 * (col/3);

        for(int i = startRow; i < startRow + 3; i++) {
            for(int j = startCol; j < startCol + 3; j++) {
                if(grid[i][j] == num) {
                    return false;
                }
            }//in
        }//out
        return true;
    }

    private static int[] findEmptyCell(int[][] grid) {
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                if(grid[i][j] == 0){
                    return new int[] {i, j};
                }
            }//in
        }//out
        return null;
    }

    public static boolean solveSudoku(int[][] grid) {
        int[] emptyCell = findEmptyCell(grid);
        if(emptyCell == null) {
            return true; //? assume it's solved
        }

        int row = emptyCell[0];
        int col = emptyCell[1];

        for(int num = 1; num <= 9; num++) {
            if(isValid(grid, row, col, num)) {
                grid[row][col] = num;
                if(solveSudoku(grid)) {
                    return true;
                }

                grid[row][col] = 0;
            }
        }
        return false; //? trigger backtracking
    }

    public static void printGrid(int[][] grid) {
        for (int i = 0; i < 9; i++) {

            // print horizontal separators
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }

            for (int j = 0; j < 9; j++) {
                System.out.print(grid[i][j] + " ");

                // print vertical separators
                if ((j + 1) % 3 == 0 && j != 8) {
                    System.out.print("| ");
                }
            }

            System.out.println();
        }
    }
}
