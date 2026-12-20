import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;

public class FileManager {

    private static final String DATA_FOLDER = "data";
    private static final String BOOKS_FILE = "data/books.csv";
    private static final String MEMBERS_FILE = "data/members.csv";
    private static final String LOANS_FILE = "data/loans.csv";

    public static void saveLibrary(Library library) {

        try {
            Files.createDirectories(Paths.get(DATA_FOLDER));

            try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(BOOKS_FILE))) {

                for (Book book : library.getBooks().values()) {

                    writer.write(
                        book.getIsbn() + ","
                        + book.getTitle() + ","
                        + book.getAuthor() + ","
                        + book.isAvailable()
                    );

                    writer.newLine();
                }
            }

            try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(MEMBERS_FILE))) {

                for (Member member : library.getMembers()) {

                    writer.write(
                        member.getId() + "," + member.getName()
                    );

                    writer.newLine();
                }
            }

            try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(LOANS_FILE))) {

                for (Member member : library.getMembers()) {

                    for (String isbn :
                         member.getBorrowedBooks().keySet()) {

                        LocalDate issueDate =
                            member.getBorrowedBooks().get(isbn);

                        writer.write(
                            member.getId() + ","
                            + isbn + ","
                            + issueDate
                        );

                        writer.newLine();
                    }
                }
            }

            System.out.println("Library data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static Library loadLibrary() {

        Library library = new Library();

        try {
            Files.createDirectories(Paths.get(DATA_FOLDER));

            Path booksPath = Paths.get(BOOKS_FILE);

            if (Files.exists(booksPath)) {

                for (String line : Files.readAllLines(booksPath)) {

                    String[] data = line.split(",", -1);

                    if (data.length == 4) {
                        try {
                            Book book = new Book(
                                data[0], data[1], data[2]
                            );

                            book.setAvailable(
                                Boolean.parseBoolean(data[3])
                            );

                            library.addBook(book);

                        } catch (Exception e) {
                            System.out.println("Skipping invalid book record.");
                        }
                    }
                }
            }

            Path membersPath = Paths.get(MEMBERS_FILE);

            if (Files.exists(membersPath)) {

                for (String line : Files.readAllLines(membersPath)) {

                    String[] data = line.split(",", -1);

                    if (data.length == 2) {
                        library.addMember(
                            new Member(data[0], data[1])
                        );
                    }
                }
            }

            Path loansPath = Paths.get(LOANS_FILE);

            if (Files.exists(loansPath)) {

                for (String line : Files.readAllLines(loansPath)) {

                    String[] data = line.split(",", -1);

                    if (data.length == 3) {

                        try {
                            String memberId = data[0];
                            String isbn = data[1];
                            LocalDate issueDate =
                                LocalDate.parse(data[2]);

                            Book book = library.getBooks().get(isbn);

                            if (book == null || !book.isAvailable()) {
                                continue;
                            }

                            for (Member member : library.getMembers()) {

                                if (member.getId().equals(memberId)) {

                                    member.borrowBook(isbn, issueDate);
                                    book.setAvailable(false);
                                    break;
                                }
                            }

                        } catch (Exception e) {
                            System.out.println("Skipping invalid loan record.");
                        }
                    }
                }
            }

            System.out.println("Library data loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        return library;
    }
}
