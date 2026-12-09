import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TeamTest {
 @Test void gamesAndLeaders() {
  assertEquals(3, Team.WIN_POINTS); assertEquals(1, Team.TIE_POINTS);
  Team hawks = new Team("Hawks"), bears = new Team("Bears"), foxes = new Team("Foxes");
  assertEquals("Hawks", hawks.getName()); assertEquals(0, hawks.getPoints());
  hawks.playGame(bears, 3, 1); bears.playGame(foxes, 1, 4);
  assertEquals(3, hawks.getPoints()); assertEquals(0, bears.getPoints()); assertEquals(3, foxes.getPoints());
  foxes.playGame(hawks, 2, 2); assertEquals(4, foxes.getPoints()); assertEquals(4, hawks.getPoints());
  assertSame(foxes, bears.leader(foxes)); assertSame(hawks, hawks.leader(foxes)); assertSame(hawks, hawks.leader(bears));
 }
}
