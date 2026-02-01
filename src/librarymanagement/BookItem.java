package librarymanagement;

public abstract class BookItem {

    // Protected fields (accessible to subclasses)
    protected String title;
    protected int bookId;
    protected String author;

    // Static final constant
    public static final int MAX_ISSUE_DAYS = 7;

    // Constructor
    public BookItem(String title, int bookId, String author) {
        this.title = title;
        this.bookId = bookId;
        this.author = author;
    }

    // Abstract method
    public abstract void displayBookDetails();
}
