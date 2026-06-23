package connect4_game;

/**
 * Interface defining the contract for displaying the Connect4 game.
 * Any class implementing this interface can serve as the game's
 * presentation layer, makes it easy to switch between different 
 * display types (console or GUI).
 */
public interface UIDisplay {
	/**
     * Displays the welcome message and game rules.
     */
    void showWelcome();

    /**
     * Renders the current board state.
     */
    void showBoard(Board board);

    /**
     * Displays whose turn it is.
     */
    void showTurnPrompt(Player player);

    /**
     * Announces the computer's move.
     */
    void showComputerMove(int col);

    /**
     * Announces the winner.
     */
    void showWinner(Player player);

    /**
     * Announces a draw.
     */
    void showDraw();

    /**
     * Displays a goodbye message.
     */
    void showGoodbye();
}
