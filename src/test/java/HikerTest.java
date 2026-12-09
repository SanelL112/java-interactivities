import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HikerTest {
    @Test void worksheetConstructorAndCopyBehavior() {
        int before = Hiker.getHikerCount();
        Hiker original = new Hiker("Ida", 10);
        Hiker partner = new Hiker("Jo", 3);
        original.setPartner(partner);
        Hiker copy = new Hiker(original);
        assertEquals("Ida", copy.getName());
        assertEquals(10, copy.getMiles());
        assertNull(copy.getPartner());
        assertEquals(before + 3, Hiker.getHikerCount());
        original.hike(20);
        assertEquals(10, copy.getMiles());
    }

    @Test void worksheetMileageRules() {
        Hiker h = new Hiker("Cam", 600);
        assertEquals(0, h.getMiles());
        h.hike(30);
        h.setMiles(-4);
        assertEquals(30, h.getMiles());
        h.setMiles(500);
        h.hike(1);
        assertEquals(500, h.getMiles());
        h.hike(-1);
        assertEquals(500, h.getMiles());
    }

    @Test void question13ResetMiles() {
        Hiker h = new Hiker("Ana", 12);
        h.resetMiles();
        assertEquals(0, h.getMiles());
    }

    @Test void question14SetPartner() {
        Hiker h = new Hiker("Ana", 12);
        Hiker other = new Hiker("Bo", 8);
        h.setPartnerPractice(other);
        assertSame(other, h.getPartner());
        h.setPartnerPractice(null);
        assertNull(h.getPartner());
    }

    @Test void question15ComparesNameContents() {
        Hiker a = new Hiker(new String("Ana"), 1);
        Hiker b = new Hiker(new String("Ana"), 2);
        Hiker c = new Hiker("Bo", 1);
        assertTrue(a.sameName(b));
        assertFalse(a.sameName(c));
    }

    @Test void question16ComparesNameAndMiles() {
        Hiker a = new Hiker(new String("Ana"), 12);
        Hiker same = new Hiker(new String("Ana"), 12);
        Hiker otherName = new Hiker("Bo", 12);
        Hiker otherMiles = new Hiker("Ana", 13);
        assertTrue(a.equals(same));
        assertFalse(a.equals(otherName));
        assertFalse(a.equals(otherMiles));
    }
}
