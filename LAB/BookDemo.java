class Book {
    int bookId;
    String title;
    String author;
    double price;

    // Static member to track total number of Book objects created
    static int totalBooks = 0;

    // Constructor to initialize book details and increment static counter
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    // Method to display book information
    void display() {
        System.out.println("Book ID: " + bookId + " | Title: " + title + 
                           " | Author: " + author + " | Price: Rs. " + price);
    }

    // Overloaded search() method 1: Search by Book ID
    boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search() method 2: Search by Title (case-insensitive)
    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    // Method accepting another Book object and returning the costlier book
    Book getCostlierBook(Book other) {
        if (this.price >= other.price) {
            return this;
        } else {
            return other;
        }
    }

    // Static method to display total books created
    static void displayTotalBooks() {
        System.out.println("Total number of books created: " + totalBooks);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        // Creating multiple Book objects
        Book b1 = new Book(101, "Effective Java", "Joshua Bloch", 650.0);
        Book b2 = new Book(102, "Clean Code", "Robert C. Martin", 550.0);
        Book b3 = new Book(103, "Head First Java", "Kathy Sierra", 720.0);

        Book[] books = {b1, b2, b3};

        // 1. Display all book details
        System.out.println("--- Book Catalog ---");
        for (Book b : books) {
            b.display();
        }

        // 2. Display total number of books using static member
        System.out.println();
        Book.displayTotalBooks();

        // 3. Demonstrate overloaded search() by Book ID
        int searchId = 102;
        System.out.println("\nSearching for Book ID: " + searchId);
        boolean foundId = false;
        for (Book b : books) {
            if (b.search(searchId)) {
                System.out.print("Match Found -> ");
                b.display();
                foundId = true;
                break;
            }
        }
        if (!foundId) {
            System.out.println("Book with ID " + searchId + " not found.");
        }

        // 4. Demonstrate overloaded search() by Title
        String searchTitle = "Head First Java";
        System.out.println("\nSearching for Title: \"" + searchTitle + "\"");
        boolean foundTitle = false;
        for (Book b : books) {
            if (b.search(searchTitle)) {
                System.out.print("Match Found -> ");
                b.display();
                foundTitle = true;
                break;
            }
        }
        if (!foundTitle) {
            System.out.println("Book titled \"" + searchTitle + "\" not found.");
        }

        // 5. Compare two Book objects and find the costlier book
        System.out.println("\nComparing \"" + b1.title + "\" and \"" + b3.title + "\":");
        Book costlier = b1.getCostlierBook(b3);
        System.out.print("Costlier Book -> ");
        costlier.display();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
