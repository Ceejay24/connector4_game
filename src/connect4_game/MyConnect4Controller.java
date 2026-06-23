package connect4_game;
import java.util.Scanner;

/**
 * Controls the flow of the Connect4 game.
 * Manages the game loop, alternating between 
 * player and computer turns, placing counters on the board,
 * and checking for win/draw conditions after each move.
 */
public class MyConnect4Controller {
	private final Board board;
    private final Player[] players;
    private final UIDisplay display;
    private final Scanner scanner;
    private int currentPlayerIndex;

    /**
     * Initialises the game controller with a new board, 
     * display, and players (human and computer).
     */
    public MyConnect4Controller() {
        this.board = new Board();
        this.display = new UIConsoleDisplay();
        this.scanner = new Scanner(System.in);

        // Player 1 is human (Red), Player 2 is computer (Yellow)
        this.players = new Player[]{
            new HumanPlayer("Player 1", Counters.RED, scanner),
            new ComputerPlayer("Computer", Counters.YELLOW, Counters.RED)
        };
        this.currentPlayerIndex = 0;
    }

    /**
     * Starts and runs the complete game of Connect4.
     */
    public void playGame() {
        display.showWelcome();
        display.showBoard(board);
        gameLoop();
        display.showGoodbye();
    }

    /**
     * Main game loop that alternates turns until there 
     * is a win or draw.
     */
    private void gameLoop() {
        while (true) {
            Player currentPlayer = getCurrentPlayer();
            display.showTurnPrompt(currentPlayer);

            // Get the player's move
            int col = currentPlayer.chooseColumn(board);

            // Show the computer's choice to the human
            if (currentPlayer instanceof ComputerPlayer) {
                display.showComputerMove(col);
            }

            // Place the counter on the board
            int row = board.dropCounter(col, currentPlayer.getCounter());
            display.showBoard(board);

            // Check for a win
            if (WinChecker.checkWin(board, row, col, currentPlayer.getCounter())) {
                display.showWinner(currentPlayer);
                return;
            }

            // Check for a draw
            if (WinChecker.checkDraw(board)) {
                display.showDraw();
                return;
            }

            // Switch to the other player
            switchPlayer();
        }
    }

    /**
     * Returns the current player based on the index.
     */
    private Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    /**
     * Switches the current player index to alternate turns.
     */
    private void switchPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % 2;
    }
}
