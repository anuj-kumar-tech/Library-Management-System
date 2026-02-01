package librarymanagement;

import java.util.ArrayList;

public class LibraryUtility {

    // Static method
    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    // Static method
    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        // Create books using overloaded constructors
        LibraryBook book1 = new LibraryBook("Java Basics", 101, "James Gosling");
        LibraryBook book2 = new LibraryBook("OOP Concepts", 102, "Bjarne Stroustrup", "Advanced OOP");

        ReferenceBook refBook = new ReferenceBook("Encyclopedia", 201, "Oxford");

        // Demonstrate issue logic
        book1.issueBook("Anuj");
        book1.issueBook("Anuj", 10);   // exceeds MAX_ISSUE_DAYS
        book1.returnBook();

        // Polymorphism
        refBook.issueBook();

        // Display details
        book1.displayBookDetails();
        refBook.displayBookDetails();

        // Collection handling
        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);

        System.out.println("Total books: " + countTotalBooks(books));
    }
}
