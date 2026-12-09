/*
 * CODECHECK PRACTICE: PLAYER
 * Replace each TODO / UnsupportedOperationException with your own code.
 *
 * 1. Give each player a name and an integer score, and use a static
 *    variable for the high score shared by all Player objects.
 * 2. The no-argument constructor uses the name "player"; the other
 *    constructor takes a name. Both start the player's score at 0.
 * 3. add(n) increases the score by n; a negative n does not change it.
 *    Update the shared high score when a player's score exceeds it.
 * 4. winning() reports whether this score equals the shared high score.
 *    toString() returns the name, a space, a colon, a space, and the score.
 * 5. equals() compares both name and score. Equal objects must also
 *    have equal hash codes, so implement hashCode() consistently.
 * 6. highScore() returns the shared value. reset() sets that value to
 *    0 without changing existing players' scores. Both methods are static.
 *
 * In IntelliJ, run PlayerTest using the green arrow next to the test class.
 * Original activity: https://codecheck.io/files/2411061818f06bb5rdb6n22caiibr8briu3
 */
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
