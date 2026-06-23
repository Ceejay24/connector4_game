package connect4_game;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A smart computer player that uses a priority-based strategy 
 * for increased difficulty:
 * 1. Win if possible (complete 4-in-a-row).
 * 2. Block the opponent's winning move.
 * 3. Prefer the centre column for strategic advantage.
 * 4. Otherwise pick a random valid column.
 */
public class ComputerPlayer extends Player {
	private final Counters opponentCounter;
    private final Random random;

    // Column priority order for better board computer control. 
    // Prioritises centre columns first, then tries others if not occupied.
    private static final int[] COLUMN_PRIORITY = {3, 2, 4, 1, 5, 0, 6};

    /**
     * Constructs a ComputerPlayer with the given name, counter, and opponent's counter.
     * @param name The name of the computer player.
     * @param counter The counter colour for the computer player.
     * @param opponentCounter The counter colour of the opponent player.
     */
    public ComputerPlayer(String name, Counters counter, Counters opponentCounter) {
        super(name, counter);
        this.opponentCounter = opponentCounter;
        this.random = new Random();
    }

    /**
     * Chooses a column to drop a counter into based on our priority.
     * @param board The current game board object.
     * @return The chosen column index (0-6).
     */
    @Override
    public int chooseColumn(Board board) {
        // Priority 1: Check if we can win immediately
        int winCol = findWinningColumn(board, getCounter());
        if (winCol != -1) {
            return winCol;
        }

        // Priority 2: Block opponent's winning move
        int blockCol = findWinningColumn(board, opponentCounter);
        if (blockCol != -1) {
            return blockCol;
        }

        // Priority 3: Prefer centre columns
        for (int col : COLUMN_PRIORITY) {
            if (!board.isColumnFull(col)) {
                return col;
            }
        }

        // Otherwise: pick any valid column at random
        return pickRandomColumn(board);
    }

    /**
     * Simulates dropping a counter in each column to find one that wins.
     * Returns the column index if found, or -1 if no winning move exists.
     */
    private int findWinningColumn(Board board, Counters counter) {
        for (int col = 0; col < Board.COLS; col++) {
            if (board.isColumnFull(col)) {
                continue;
            }
            // Simulate placing the counter
            int row = board.dropCounter(col, counter);
            boolean wins = WinChecker.checkWin(board, row, col, counter);
            // Undo the simulation
            board.removeTopCounter(col);
            
            if (wins) {
                return col;
            }
        }
        return -1;
    }

    /**
     * Picks a random valid (non-full) column if no other 
     * moves (winning or blocking) are available.
     */
    private int pickRandomColumn(Board board) {
        List<Integer> validColumns = new ArrayList<>();
        for (int col = 0; col < Board.COLS; col++) {
            if (!board.isColumnFull(col)) {
                validColumns.add(col);
            }
        }
        return validColumns.get(random.nextInt(validColumns.size()));
    }
}
