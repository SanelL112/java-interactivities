import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class LibraryBookTest {
 @Test void constructorsAndStatistics() {
  int before = LibraryBook.getTotalBooks(), previousMax = LibraryBook.getMaxPages();
  LibraryBook a = new LibraryBook(), b = new LibraryBook("Holes", "Louis Sachar", 233), c = new LibraryBook("Bad", "Author", 0);
  assertEquals("Unknown", a.getTitle()); assertEquals("Anonymous", a.getAuthor()); assertEquals(100, a.getPages());
  assertEquals("Holes by Louis Sachar has 233 pages", b.toString()); assertEquals(100, c.getPages());
  assertEquals(before + 3, LibraryBook.getTotalBooks()); assertEquals(Math.max(previousMax, 233), LibraryBook.getMaxPages());
 }
 @Test void equality() {
  LibraryBook a = new LibraryBook("Holes", "Louis Sachar", 233), b = new LibraryBook("Holes", "Louis Sachar", 233), c = new LibraryBook("Holes", "Louis Sachar", 234);
  assertEquals(a,b); assertEquals(a.hashCode(),b.hashCode()); assertNotEquals(a,c); assertNotEquals(a,null);
 }
}
