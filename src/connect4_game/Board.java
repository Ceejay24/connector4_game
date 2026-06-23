package connect4_game;

/**
 * Represents the 6-row by 7-column Connect4 game board.
 * Used to simulate the entire game behaviour, including 
 * dropping and removing counters, checking for wins, and 
 * determining if the board is full.
 * Row 0 is the top; row 5 is the bottom.
 */
public class Board {
	public static final int ROWS = 6;
    public static final int COLS = 7;

    private final Counters[][] grid;

    /**
     * Initialises an empty board with all cells set to EMPTY.
     */
    public Board() {
        grid = new Counters[ROWS][COLS];
        // Resets the board with EMPTY counters
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                grid[row][col] = Counters.EMPTY;
            }
        }
    }

    /**
     * Returns the counter at the specified position.
     */
    public Counters getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Checks whether a column is completely full.
     */
    public boolean isColumnFull(int col) {
        return grid[0][col] != Counters.EMPTY;
    }

    /**
     * Checks whether every cell on the board is occupied.
     */
    public boolean isFull() {
        for (int col = 0; col < COLS; col++) {
            if (!isColumnFull(col)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Drops a counter into the specified column.
     * Returns the row where the counter landed, or -1 if the column is full.
     */
    public int dropCounter(int col, Counters counter) {
        if (col < 0 || col >= COLS || isColumnFull(col)) {
            return -1;
        }
        for (int row = ROWS - 1; row >= 0; row--) {
            if (grid[row][col] == Counters.EMPTY) {
                grid[row][col] = counter;
                return row;
            }
        }
        return -1;
    }

    /**
     * Removes the topmost counter from a column..
     */
    public void removeTopCounter(int col) {
        for (int row = 0; row < ROWS; row++) {
            if (grid[row][col] != Counters.EMPTY) {
                grid[row][col] = Counters.EMPTY;
                return;
            }
        }
    }
}
