package connect4_game;

/**
 * Enum representing the possible counters in the game.
 */
public enum Counters {
	RED('R'),
    YELLOW('Y'),
    EMPTY('.');

    // The character symbol associated with the counter.
    private final char symbol;

    /**
     * Constructor for Counters enum.
     * @param symbol The character symbol for the counter.
     */
    Counters(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Returns the character symbol of the counter.
     * @return The character symbol.
     */
    public char getSymbol() {
        return symbol;
    }
}
