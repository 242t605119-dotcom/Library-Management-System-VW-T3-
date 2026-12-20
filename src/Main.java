import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = FileManager.loadLibrary();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List Overdue Books");
            System.out.println("7. Display Books Sorted by Title");
            System.out.println("8. Display Borrowed Books Sorted by Due Date");
            System.out.println("9. Display All Books");
            System.out.println("10. Save Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(isbn, title, author));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    library.addMember(new Member(id, name));
                    break;

                case 3:
                    System.out.print("Enter title or author to search: ");
                    String keyword = sc.nextLine();

                    ArrayList<Book> results = library.searchBooks(keyword);

                    if (results.isEmpty()) {
                        System.out.println("No books found!");
                    } else {
                        for (Book book : results) {
                            System.out.println(book);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();

                    System.out.print("Enter ISBN: ");
                    String issueIsbn = sc.nextLine();

                    library.issueBook(memberId, issueIsbn);
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    String returnMemberId = sc.nextLine();

                    System.out.print("Enter ISBN: ");
                    String returnIsbn = sc.nextLine();

                    library.returnBook(returnMemberId, returnIsbn);
                    break;

                case 6:
                    ArrayList<String> overdue = library.listOverdueBooks();

                    if (overdue.isEmpty()) {
                        System.out.println("No overdue books!");
                    } else {
                        for (String book : overdue) {
                            System.out.println(book);
                        }
                    }
                    break;

                case 7:
                    for (Book book : library.getBooksSortedByTitle()) {
                        System.out.println(book);
                    }
                    break;

                case 8:
                    ArrayList<String> borrowed =
                        library.getBorrowedBooksSortedByDueDate();

                    if (borrowed.isEmpty()) {
                        System.out.println("No borrowed books!");
                    } else {
                        for (String book : borrowed) {
                            System.out.println(book);
                        }
                    }
                    break;

                case 9:
                    for (Book book : library.getBooks().values()) {
                        System.out.println(book);
                    }
                    break;

                case 10:
                    FileManager.saveLibrary(library);
                    break;

                case 0:
                    FileManager.saveLibrary(library);
                    System.out.println("Thank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
