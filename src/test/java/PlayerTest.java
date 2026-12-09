import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PlayerTest {
 @BeforeEach void reset() { Player.reset(); }
 @Test void scoresAndHighScore() {
  Player a = new Player("John"), b = new Player(); assertEquals("player : 0", b.toString());
  a.add(10); a.add(-5); assertEquals("John : 10", a.toString()); assertEquals(10, Player.highScore());
  assertTrue(a.winning()); assertFalse(b.winning()); b.add(10); assertTrue(b.winning());
  Player.reset(); assertEquals(0, Player.highScore()); assertEquals("John : 10", a.toString());
 }
 @Test void equality() {
  Player a = new Player("Bill"), b = new Player("Bill"), c = new Player("Other");
  a.add(10); b.add(5); b.add(5); c.add(10); assertEquals(a,b); assertEquals(a.hashCode(),b.hashCode()); assertNotEquals(a,c);
  b.add(3); assertNotEquals(a,b); assertNotEquals(a,null);
 }
}
