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
