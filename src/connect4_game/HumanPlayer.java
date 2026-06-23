package connect4_game;
import java.util.Scanner;

/**
 * Represents a human player in the Connect4 game.
 * Handles user input for choosing a column to drop their counter.
 */
public class HumanPlayer extends Player {
	private final Scanner scanner;

    /**
     * Constructs a HumanPlayer with the given name, counter, and input scanner.
     * @param name The name of the player.
     * @param counter The counter colour for the player (RED or YELLOW).
     * @param scanner The Scanner object for reading user input.
     */
    public HumanPlayer(String name, Counters counter, Scanner scanner) {
        super(name, counter);
        this.scanner = scanner;
    }
    
    /**
     * Prompts the human player to choose a column to drop their counter.
     * Validates input to ensure it is a number between 1 and 7 and that the column is not full.
     * @param board The current game board.
     * @return The chosen column index (0-6).
     */
    @Override
    public int chooseColumn(Board board) {
        while (true) {
            System.out.print("Enter column (1-7): ");
            String input = scanner.nextLine().trim();

            // Check the input is a valid integer
            int col;
            try {
                col = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                continue;
            }

            // Check the column is in range (user enters 1-7, we convert to 0-6)
            if (col < 1 || col > Board.COLS) {
                System.out.println("Column must be between 1 and 7.");
                continue;
            }

            // Convert to 0-indexed
            int colIndex = col - 1;

            // Check the column is not full
            if (board.isColumnFull(colIndex)) {
                System.out.println("That column is full. Choose another.");
                continue;
            }

            return colIndex;
        }
    }
}
