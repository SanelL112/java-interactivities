/*
 * CODECHECK PRACTICE: STAPLER
 * Replace each TODO / UnsupportedOperationException with your own code.
 *
 * 1. The no-argument constructor starts with 0 staples, capacity 250,
 *    and closed. The three-argument constructor uses the supplied values.
 * 2. The copy constructor starts with the same staples, capacity, and
 *    open/closed state as the supplied stapler. Each object then has
 *    its own state.
 * 3. closeStapler() closes it; openStapler() opens it.
 * 4. staple() removes one staple only when the stapler is closed and
 *    contains at least one staple. Otherwise, leave the count unchanged.
 * 5. addStaples(moreStaples) adds staples only when the stapler is open
 *    and must never raise the count above capacity.
 * 6. numStaples(), getCapacity(), and isClosed() return the respective
 *    current values.
 *
 * In IntelliJ, run StaplerTest using the green arrow next to the test class.
 * Original activity: https://codecheck.io/files/2411062000azbggl8kein0pmt7xsrkbfrjg
 */
/** A stapler works only when closed and nonempty; refill only when open, up to capacity. */
public class Stapler {
    private int myStaples;
    private int myCapacity;
    private boolean myClosed;
    /** Start empty, with capacity 250, and closed. */
    public Stapler() {
        myStaples = 0;
        myCapacity = 250;
        myClosed = false;
    }
    /** The arguments are valid. */
    public Stapler(int staples, int capacity, boolean closed) {
        myStaples = staples;
        myCapacity = capacity;
        myClosed = closed;
    }
    /** Copy all three values from temp. */
    public Stapler(Stapler temp) {
        myStaples = temp.myStaples;
        myCapacity = temp.myCapacity;
        myClosed = temp.myClosed;
    }
    public void closeStapler() {
        myClosed = true;
    }
    public void openStapler() {
        myClosed = false;
    }
    public void staple() {

    }
    public void addStaples(int moreStaples) { throw new UnsupportedOperationException("TODO: addStaples"); }
    public int numStaples() { throw new UnsupportedOperationException("TODO: numStaples"); }
    public int getCapacity() { throw new UnsupportedOperationException("TODO: getCapacity"); }
    public boolean isClosed() { throw new UnsupportedOperationException("TODO: isClosed"); }
}
