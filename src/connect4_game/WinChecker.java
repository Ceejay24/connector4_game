package connect4_game;

/**
 * A class that checks for winning conditions in the Connect4 game.
 * It checks for horizontal, vertical, and diagonal wins after a counter is placed.
 */
public class WinChecker {
	private static final int WIN_LENGTH = 4;

    /**
     * Checks if placing a counter at (row, col) results in a win.
     * Examines horizontal, vertical, and both diagonal directions.
     */
    public static boolean checkWin(Board board, int row, int col, Counters counter) {
        // Horizontal: left and right checks
        if (countLine(board, row, col, 0, -1, counter) + countLine(board, row, col, 0, 1, counter) + 1 >= WIN_LENGTH) {
            return true;
        }
        // Vertical: up and down checks
        if (countLine(board, row, col, -1, 0, counter) + countLine(board, row, col, 1, 0, counter) + 1 >= WIN_LENGTH) {
            return true;
        }
        // Diagonal: top-left to bottom-right checks
        if (countLine(board, row, col, -1, -1, counter) + countLine(board, row, col, 1, 1, counter) + 1 >= WIN_LENGTH) {
            return true;
        }
        // Diagonal: top-right to bottom-left checks
        return countLine(board, row, col, -1, 1, counter) + countLine(board, row, col, 1, -1, counter) + 1 >= WIN_LENGTH;
    }

    /**
     * Checks if the board is completely full (draw condition).
     */
    public static boolean checkDraw(Board board) {
        return board.isFull();
    }

    /**
     * Counts consecutive matching board counters in one direction from (row, col),
     * not including the starting position itself.
     */
    private static int countLine(Board board, int row, int col, int dRow, int dCol, Counters counter) {
        int count = 0;
        int r = row + dRow;
        int c = col + dCol;
        while (r >= 0 && r < Board.ROWS && c >= 0 && c < Board.COLS && board.getCell(r, c) == counter) {
            count++;
            r += dRow;
            c += dCol;
        }
        return count;
    }
}
