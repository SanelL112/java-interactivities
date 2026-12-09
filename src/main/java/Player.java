/** Each player starts at zero; a shared high score tracks the highest score reached. */
public class Player {
    // TODO: add instance and static variables.
    /** The default name is "player". */
    public Player() { throw new UnsupportedOperationException("TODO: default constructor"); }
    public Player(String name) { throw new UnsupportedOperationException("TODO: constructor"); }
    /** Increase score by n unless n is negative; update the high score when exceeded. */
    public void add(int n) { throw new UnsupportedOperationException("TODO: add"); }
    /** True when this player's score equals the shared high score. */
    public boolean winning() { throw new UnsupportedOperationException("TODO: winning"); }
    /** Return name + " : " + score. */
    @Override public String toString() { throw new UnsupportedOperationException("TODO: toString"); }
    /** Players are equal when their names and scores match. */
    @Override public boolean equals(Object other) { throw new UnsupportedOperationException("TODO: equals"); }
    @Override public int hashCode() { throw new UnsupportedOperationException("TODO: hashCode consistent with equals"); }
    public static int highScore() { throw new UnsupportedOperationException("TODO: highScore"); }
    /** Reset the shared high score to zero, without changing player scores. */
    public static void reset() { throw new UnsupportedOperationException("TODO: reset"); }
}
