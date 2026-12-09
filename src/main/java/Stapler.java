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

    }
    public void openStapler() { throw new UnsupportedOperationException("TODO: openStapler"); }
    public void staple() { throw new UnsupportedOperationException("TODO: staple"); }
    public void addStaples(int moreStaples) { throw new UnsupportedOperationException("TODO: addStaples"); }
    public int numStaples() { throw new UnsupportedOperationException("TODO: numStaples"); }
    public int getCapacity() { throw new UnsupportedOperationException("TODO: getCapacity"); }
    public boolean isClosed() { throw new UnsupportedOperationException("TODO: isClosed"); }
}
