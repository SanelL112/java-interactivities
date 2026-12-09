/*
 * UNIT 3 REVIEW - QUESTION 17: ROPE
 * Write the Rope class. Replace each TODO with your own implementation.
 *
 * A rope's length is in centimeters, from 1 through 1000 inclusive.
 * - Rope() creates a 100 cm rope.
 * - Rope(int length) uses the given length, or 100 if it is invalid.
 * - Count every Rope created, including pieces created by cut().
 * - getLength() returns this rope's length.
 * - cut(n): if n is positive and shorter than this rope, shorten this
 *   rope by n and return a new Rope of length n. Otherwise, do not change
 *   this rope or create another; return null.
 * - isLongerThan(other) returns true only if this rope is longer.
 * - getRopeCount() is static and returns the number created.
 * - toString() returns, for example, "Rope: 75 cm".
 *
 * Run RopeTest in IntelliJ using its green arrow. The tests will fail until
 * you implement the class. They check examples and boundary cases.
 */
public class Rope {
    // TODO: add an instance variable for length and a static count.
    public Rope() { throw new UnsupportedOperationException("TODO: Rope()"); }
    public Rope(int length) { throw new UnsupportedOperationException("TODO: Rope(int)"); }
    public int getLength() { throw new UnsupportedOperationException("TODO: getLength"); }
    public Rope cut(int n) { throw new UnsupportedOperationException("TODO: cut"); }
    public boolean isLongerThan(Rope other) { throw new UnsupportedOperationException("TODO: isLongerThan"); }
    public static int getRopeCount() { throw new UnsupportedOperationException("TODO: getRopeCount"); }
    @Override public String toString() { throw new UnsupportedOperationException("TODO: toString"); }
}
