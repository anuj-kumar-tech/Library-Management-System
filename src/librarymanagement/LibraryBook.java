package librarymanagement;

public class LibraryBook extends BookItem {

    // Encapsulation (private fields)
    private boolean isAvailable = true;
    private String issuedTo = "None";
    private String description;

    // Constructor Overloading
    public LibraryBook(String title, int bookId, String author) {
        super(title, bookId, author);
        this.description = "No description provided.";
    }

    public LibraryBook(String title, int bookId, String author, String description) {
        super(title, bookId, author);
        this.description = description;
    }

    // Getters & Setters
    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    // Implement abstract method
    @Override
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Book ID: " + bookId);
        System.out.println("Author: " + author);
        System.out.println("Description: " + description);
        System.out.println("Available: " + isAvailable);
        System.out.println("Issued To: " + issuedTo);
    }

    // Issue book (no arguments)
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = "Unknown";
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book already issued.");
        }
    }

    // Method Overloading
    public void issueBook(String studentName) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println("Book issued to " + studentName);
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void issueBook(String studentName, int issueDurationDays) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println("Book issued to " + studentName);

            if (issueDurationDays > MAX_ISSUE_DAYS) {
                System.out.println("Warning: Issue duration exceeds MAX_ISSUE_DAYS.");
            }
        } else {
            System.out.println("Book already issued.");
        }
    }

    // Return book
    public void returnBook() {
        isAvailable = true;
        issuedTo = "None";
        System.out.println("Book returned successfully.");
    }

    // Optional enhancement
    @Override
    public String toString() {
        return "LibraryBook [title=" + title + ", bookId=" + bookId +
                ", author=" + author + ", available=" + isAvailable + "]";
    }
}
