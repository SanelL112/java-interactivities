/** Each book has a title, author, and positive page count. Both constructors update the shared count and maximum pages. */
public class LibraryBook {
    // TODO: add instance and static variables.
    /** Default values: Unknown, Anonymous, 100 pages. */
    public LibraryBook() { throw new UnsupportedOperationException("TODO: default constructor"); }
    /** Use 100 pages if pages is not positive. */
    public LibraryBook(String title, String author, int pages) { throw new UnsupportedOperationException("TODO: constructor"); }
    public String getTitle() { throw new UnsupportedOperationException("TODO: getTitle"); }
    public String getAuthor() { throw new UnsupportedOperationException("TODO: getAuthor"); }
    public int getPages() { throw new UnsupportedOperationException("TODO: getPages"); }
    /** Return "[title] by [author] has [pages] pages". */
    @Override public String toString() { throw new UnsupportedOperationException("TODO: toString"); }
    /** Books are equal when all three values match. */
    @Override public boolean equals(Object other) { throw new UnsupportedOperationException("TODO: equals"); }
    @Override public int hashCode() { throw new UnsupportedOperationException("TODO: hashCode consistent with equals"); }
    public static int getTotalBooks() { throw new UnsupportedOperationException("TODO: getTotalBooks"); }
    public static int getMaxPages() { throw new UnsupportedOperationException("TODO: getMaxPages"); }
}
