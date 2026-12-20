import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Map;
import java.time.LocalDate;

public class Library {

    private HashMap<String, Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new HashMap<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book already exists!");
            return;
        }

        books.put(book.getIsbn(), book);
        System.out.println("Book added successfully!");
    }

    public void addMember(Member member) {
        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                System.out.println("Member already exists!");
                return;
            }
        }

        members.add(member);
        System.out.println("Member added successfully!");
    }

    public ArrayList<Book> searchBooks(String keyword) {

        ArrayList<Book> result = new ArrayList<>();

        for (Book book : books.values()) {

            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                result.add(book);
            }
        }

        result.sort(Comparator.comparing(Book::getTitle));

        return result;
    }

    public void issueBook(String memberId, String isbn) {

        Member selectedMember = null;

        for (Member member : members) {
            if (member.getId().equals(memberId)) {
                selectedMember = member;
                break;
            }
        }

        if (selectedMember == null) {
            System.out.println("Member not found!");
            return;
        }

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        selectedMember.borrowBook(isbn, LocalDate.now());
        book.setAvailable(false);

        System.out.println("Book issued successfully!");
        System.out.println("Due Date: " + LocalDate.now().plusDays(14));
    }

    public void returnBook(String memberId, String isbn) {

        for (Member member : members) {

            if (member.getId().equals(memberId)
                && member.getBorrowedBooks().containsKey(isbn)) {

                member.returnBook(isbn);
                books.get(isbn).setAvailable(true);

                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Borrowed book record not found!");
    }

    public ArrayList<String> listOverdueBooks() {

        ArrayList<String> overdueBooks = new ArrayList<>();

        for (Member member : members) {

            for (Map.Entry<String, LocalDate> entry :
                 member.getBorrowedBooks().entrySet()) {

                LocalDate dueDate = entry.getValue().plusDays(14);

                if (LocalDate.now().isAfter(dueDate)) {

                    overdueBooks.add(
                        "ISBN: " + entry.getKey()
                        + ", Member: " + member.getName()
                        + ", Due Date: " + dueDate
                    );
                }
            }
        }

        overdueBooks.sort(Comparator.comparing(
            item -> LocalDate.parse(
                item.substring(item.lastIndexOf(": ") + 2)
            )
        ));

        return overdueBooks;
    }

    public ArrayList<Book> getBooksSortedByTitle() {

        ArrayList<Book> sortedBooks =
            new ArrayList<>(books.values());

        sortedBooks.sort(Comparator.comparing(Book::getTitle));

        return sortedBooks;
    }

    public ArrayList<String> getBorrowedBooksSortedByDueDate() {

        ArrayList<String> borrowedBooks = new ArrayList<>();

        for (Member member : members) {

            for (Map.Entry<String, LocalDate> entry :
                 member.getBorrowedBooks().entrySet()) {

                LocalDate dueDate = entry.getValue().plusDays(14);

                borrowedBooks.add(
                    "ISBN: " + entry.getKey()
                    + ", Member: " + member.getName()
                    + ", Due Date: " + dueDate
                );
            }
        }

        borrowedBooks.sort(Comparator.comparing(
            item -> LocalDate.parse(
                item.substring(item.lastIndexOf(": ") + 2)
            )
        ));

        return borrowedBooks;
    }

    public HashMap<String, Book> getBooks() {
        return books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }
}
