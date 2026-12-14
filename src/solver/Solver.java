package solver;

public class Solver implements SudokuSolver{
    private int[][] grid = new int[9][9];

    public Solver() {
    }

    private void checkBounds(int row, int col) {
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            throw new IndexOutOfBoundsException("ogiltiga position");
        }
    }

    @Override
    public void set(int row, int col, int digit) {
        checkBounds(row, col);
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("ogiltig siffra");
        }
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
    }

    @Override
    public boolean isValid(int row, int col) {
        checkBounds(row, col);
        int digit = grid [row][col];
        if (digit == 0) {
            return true;
        }
        for (int i = 0; i < 9; i++) {
            if (i != row && grid[i][col] == digit) {
                return false;
            }
            if (i != col && grid[row][i] == digit) {
                return false;
            }
        }
        int boxRow = (row/3)*3;
        int boxCol = (col/3)*3;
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
            throw new IllegalArgumentException("setGrid, ogiltig kolumn");
        }
        for (int r = 0; r < 9; r++) {
            if (m[r] == null || m[r].length != 9) {
                throw new IllegalArgumentException("setGrid, ogiltig rad");
            }
            for (int c = 0; c < 9; c++) {
                if (m[r][c] < 0 || m[r][c] > 9) {
                    throw new IllegalArgumentException("setGrid, ogiltig siffra");
                }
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
        int [][] matrix = new int[9][9];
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
        return solve(0,0);
    }

    private boolean solve(int row, int col) {
        //alla rader ok
        if (row == 9) {
            return true;
        }
        //alla rutor i en rad ok
        if (col == 9) {
            return solve(row + 1, 0);
        }
        //finns redan siffara, hoppa över
        if (grid[row][col] != 0) {
            return solve(row, col + 1);
        }
        //tom ruta, testar lösning
        for (int digit = 1; digit <= 9; digit++) {
            grid[row][col] = digit;
            if (isValid(row, col) && solve(row, col + 1)){
                return true;
            }
        }
        grid[row][col] = 0; //backtrack
        return false;
    }

}
