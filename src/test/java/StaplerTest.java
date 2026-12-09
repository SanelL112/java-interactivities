import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class StaplerTest {
 @Test void defaultsAndRefilling() {
  Stapler s = new Stapler(); assertEquals(0, s.numStaples()); assertEquals(250, s.getCapacity()); assertTrue(s.isClosed());
  s.staple(); s.addStaples(5); assertEquals(0, s.numStaples());
  s.openStapler(); s.addStaples(200); assertEquals(200, s.numStaples()); s.staple(); assertEquals(200, s.numStaples());
  s.addStaples(100); assertEquals(250, s.numStaples()); s.closeStapler(); s.staple(); assertEquals(249, s.numStaples());
 }
 @Test void copyIsIndependent() {
  Stapler a = new Stapler(100, 500, false), b = new Stapler(a);
  assertEquals(100, b.numStaples()); assertEquals(500, b.getCapacity()); assertFalse(b.isClosed());
  a.closeStapler(); a.staple(); assertEquals(100, b.numStaples()); assertFalse(b.isClosed());
 }
}
