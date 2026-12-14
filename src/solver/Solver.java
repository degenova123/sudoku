package solver;

public class Solver implements SudokuSolver{
    private int[][] grid = new int[9][9];
    private int operations = 0;

    public Solver() {
    }

    private void checkBounds(int row, int col) {
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            throw new IndexOutOfBoundsException("invalid position");
        }
    }

    private void checkDigit(int digit) {
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("invalid digit");
        }
    }

    @Override
    public void set(int row, int col, int digit) {
        checkBounds(row, col);
        checkDigit(digit);
        grid[row][col] = digit;
    }

    @Override
    public int get(int row, int col) {
        checkBounds(row, col);
        return grid[row][col];
    }

    @Override
    public void clear(int row, int col) {
        checkBounds(row, col);
        grid[row][col] = 0;
    }

    @Override
    public void clearAll() {
        grid = new int[9][9];
        resetOperations();
    }

    @Override
    public boolean isValid(int row, int col) {
        checkBounds(row, col);
        // get digit in cell
        int digit = grid [row][col];
        if (digit == 0) {
            return true;
        }
        // check entire column and row for conflict
        for (int i = 0; i < 9; i++) {
            if (i != row && grid[i][col] == digit) {
                return false;
            }
            if (i != col && grid[row][i] == digit) {
                return false;
            }
        }
        // get first cell in sub-grid for row and column
        // doing int division gives us the floor-rounded value
        int boxRow = (row/3)*3;
        int boxCol = (col/3)*3;

        // check for conflict in sub-grid
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if((r != row || c != col) && grid[r][c] == digit) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isAllValid() {
        // iterate over each cell in puzzle and verify
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if(!isValid(r,c)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void setGrid(int[][] m) {
        if (m == null || m.length != 9) {
            throw new IllegalArgumentException(
                "setGrid, invalid column configuration"
            );
        }

        for (int r = 0; r < 9; r++) {
            if (m[r] == null || m[r].length != 9) {
                throw new IllegalArgumentException(
                    "setGrid, invalid row configuration"
                );
            }
            for (int c = 0; c < 9; c++) {
                checkDigit(m[r][c]);
            }
        }
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                grid[r][c] = m[r][c];
            }
        }
    }

    @Override
    public int[][] getGrid() {
        // collect grid and return
        int[][] matrix = new int[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                matrix[r][c] = grid[r][c];
            }
        }
        return matrix;
    }

    @Override
    public boolean solve() {
        if (!isAllValid()) {
            return false;
        }
        return solveCell(0,0);
    }

    private boolean solveCell(int row, int col) {
        operations++;
        // all rows OK
        if (row == 9) {
            return true;
        }
        // all rows in column OK
        if (col == 9) {
            return solveCell(row + 1, 0);
        }
        // cell already filled, skip
        if (grid[row][col] != 0) {
            return solveCell(row, col + 1);
        }
        // cell empty, brute force
        for (int digit = 1; digit <= 9; digit++) {
            grid[row][col] = digit;
            if (isValid(row, col) && solveCell(row, col + 1)){
                return true;
            }
        }
        grid[row][col] = 0; // backtrack
        return false;
    }

    public int getOperations() {
        return operations;
    }

    public void resetOperations() {
        operations = 0;
    }
}
