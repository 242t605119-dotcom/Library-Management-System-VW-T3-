import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;

public class Member {

    private String id;
    private String name;

    private HashMap<String, LocalDate> borrowedBooks;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public HashMap<String, LocalDate> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(String isbn, LocalDate issueDate) {
        borrowedBooks.put(isbn, issueDate);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    @Override
    public String toString() {
        return "Member ID: " + id +
               ", Name: " + name +
               ", Borrowed Books: " + borrowedBooks;
    }
}
