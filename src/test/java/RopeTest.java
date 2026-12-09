import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RopeTest {
    @Test void constructorsValidateLengths() {
        assertEquals(100, new Rope().getLength());
        assertEquals(1, new Rope(1).getLength());
        assertEquals(1000, new Rope(1000).getLength());
        assertEquals(100, new Rope(0).getLength());
        assertEquals(100, new Rope(1001).getLength());
    }

    @Test void cutReturnsNewRopeAndCountsIt() {
        int before = Rope.getRopeCount();
        Rope a = new Rope(120);
        Rope b = new Rope();
        Rope c = a.cut(45);
        assertNotNull(c);
        assertNotSame(a, c);
        assertEquals(75, a.getLength());
        assertEquals(45, c.getLength());
        assertEquals("Rope: 75 cm", a.toString());
        assertEquals("Rope: 45 cm", c.toString());
        assertTrue(a.isLongerThan(c));
        assertFalse(c.isLongerThan(a));
        assertFalse(b.isLongerThan(new Rope(100)));
        assertEquals(before + 4, Rope.getRopeCount());
    }

    @Test void invalidCutsDoNotChangeRopeOrCount() {
        Rope a = new Rope(75);
        int before = Rope.getRopeCount();
        assertNull(a.cut(75));
        assertNull(a.cut(76));
        assertNull(a.cut(0));
        assertNull(a.cut(-5));
        assertEquals(75, a.getLength());
        assertEquals(before, Rope.getRopeCount());
    }
}
