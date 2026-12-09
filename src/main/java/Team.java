/*
 * CODECHECK PRACTICE: TEAM
 * Replace each TODO / UnsupportedOperationException with your own code.
 *
 * 1. Store each team's name and points. A new team starts at 0 points.
 * 2. The constructor takes the name. getName() and getPoints() return
 *    the current values. The two point constants are already provided.
 * 3. playGame(other, myScore, otherScore): give 3 points to the team
 *    with the higher game score. On a tie, give each team 1 point.
 *    The losing team gets no points; the other team can be the winner.
 * 4. leader(other): return the actual Team with more accumulated points.
 *    If points are tied, return this Team.
 *
 * In IntelliJ, run TeamTest using the green arrow next to the test class.
 * Original activity: https://codecheck.io/files/2611171456xqbfhczn7vpk4uei56ile8dp
 */
/** A team starts with zero points. A win earns 3 points; a tie earns 1 point for each team. */
public class Team {
    public static final int WIN_POINTS = 3;
    public static final int TIE_POINTS = 1;
    // TODO: add instance variables.
    public Team(String name) { throw new UnsupportedOperationException("TODO: Team constructor"); }
    public String getName() { throw new UnsupportedOperationException("TODO: getName"); }
    public int getPoints() { throw new UnsupportedOperationException("TODO: getPoints"); }
    /** Award points to the winner, or to both teams on a tie. */
    public void playGame(Team other, int myScore, int otherScore) { throw new UnsupportedOperationException("TODO: playGame"); }
    /** Return the actual team with more points; return this team on a tie. */
    public Team leader(Team other) { throw new UnsupportedOperationException("TODO: leader"); }
}
