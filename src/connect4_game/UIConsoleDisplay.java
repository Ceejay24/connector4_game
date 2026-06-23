package connect4_game;

/**
 * A console-based implementation of the UIDisplay interface.
 * Responsible for displaying game information, status messages, 
 * and prompts to the console.
 */
public class UIConsoleDisplay implements UIDisplay {
	/**
     * Displays the welcome message and game rules.
     */
    @Override
    public void showWelcome() {
        System.out.println("==========================================");
        System.out.println("          WELCOME TO CONNECT 4            ");
        System.out.println("==========================================");
        System.out.println();
        System.out.println("Rules:");
        System.out.println("1. Players take turns dropping counters into columns.");
        System.out.println("2. Counters fall to the lowest available row.");
        System.out.println("3. Connect 4 counters in a row to win");
        System.out.println("  (horizontally, vertically, or diagonally).");
        System.out.println();
        System.out.println("You are Player 1 (R = Red).");
        System.out.println("The computer is Player 2 (Y = Yellow).");
        System.out.println("Enter a column number (1-7) to make your move.");
        System.out.println();
    }

    /**
     * Renders the current board state to the console.
     */
    @Override
    public void showBoard(Board board) {
        System.out.println();
        for (int row = 0; row < Board.ROWS; row++) {
            System.out.print("|");
            for (int col = 0; col < Board.COLS; col++) {
                Counters counter = board.getCell(row, col);
                if (counter == Counters.EMPTY) {
                    System.out.print("   |");
                } else {
                    System.out.print(" " + counter.getSymbol() + " |");
                }
            }
            System.out.println();
        }
        System.out.println("-----------------------------");
        System.out.println("  1   2   3   4   5   6   7  ");
        System.out.println();
    }

    /**
     * Displays whose turn it is.
     */
    @Override
    public void showTurnPrompt(Player player) {
        System.out.println(player.getName() + "'s turn (" + player.getCounter().getSymbol() + "):");
    }

    /**
     * Announces the computer's move.
     */
    @Override
    public void showComputerMove(int col) {
        System.out.println("Computer chose column " + (col + 1) + ".");
    }

    /**
     * Announces the winner.
     */
    @Override
    public void showWinner(Player player) {
        System.out.println("==========================================");
        System.out.println("  " + player.getName() + " wins!");
        System.out.println("==========================================");
    }

    /**
     * Announces a draw.
     */
    @Override
    public void showDraw() {
        System.out.println("The game is a draw!");
    }

    /**
     * Displays the goodbye message.
     */
    @Override
    public void showGoodbye() {
        System.out.println("Thank you for playing Connect4. Goodbye!");
    }
}
