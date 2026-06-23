package connect4_game;

/**
 * Abstract base class representing a Connect 4 player.
 * Subclasses implement their own strategy for choosing a column.
 */
public abstract class Player {
	private final String name;
    private final Counters counter;

    /**
     * Constructs a player with a name and counter colour.
     * @param name The player's name.
     * @param counter The counter colour (RED or YELLOW).
     */
    protected Player(String name, Counters counter) {
        this.name = name;
        this.counter = counter;
    }

    /**
     * Returns the player's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the player's counter colour.
     */
    public Counters getCounter() {
        return counter;
    }

    /**
     * Choose a column to drop a counter into.
     * Implementations must return a valid column index (0-6).
     * @param board The current game board instance.
     */
    public abstract int chooseColumn(Board board);
}
