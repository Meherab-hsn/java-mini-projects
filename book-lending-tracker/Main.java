import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    showBooks();
                    break;
                case 3:
                    searchBooks();
                    break;
                case 4:
                    lendBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    showOverdueBooks();
                    break;
                case 7:
                    sortBooksByTitle();
                    break;
                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- My Bookshelf ---");
        System.out.println("1. Add a book");
        System.out.println("2. Show all books");
        System.out.println("3. Search by title or author");
        System.out.println("4. Lend a book");
        System.out.println("5. Return a book");
        System.out.println("6. Show overdue books");
        System.out.println("7. Sort books by title");
        System.out.println("8. Exit");
    }

    // add a new book to my shelf
    private static void addBook() {
        System.out.print("Book title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        books.add(new Book(title, author));
        System.out.println("Book added to your shelf.");
    }

    // show every book with its status
    private static void showBooks() {
        if (books.isEmpty()) {
            System.out.println("Your shelf is empty. Add a book first.");
            return;
        }

        System.out.println("\n--- All Books ---");
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            String status = book.isAvailable()
                    ? "Available"
                    : "With " + book.getBorrower() + " (due " + book.getDueDate() + ")";
            System.out.println((i + 1) + ". " + book.getTitle()
                    + " by " + book.getAuthor() + " - " + status);
        }
    }

    // search by title or author, case does not matter
    private static void searchBooks() {
        if (books.isEmpty()) {
            System.out.println("Your shelf is empty. Add a book first.");
            return;
        }

        System.out.print("Search title or author: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)) {
                String status = book.isAvailable()
                        ? "Available"
                        : "With " + book.getBorrower() + " (due " + book.getDueDate() + ")";
                System.out.println(book.getTitle() + " by " + book.getAuthor() + " - " + status);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found for: " + keyword);
        }
    }

    // lend a book to a friend with a due date
    private static void lendBook() {
        showBooks();
        if (books.isEmpty()) {
            return;
        }

        int number = readInt("Which book number? ");
        if (number < 1 || number > books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book book = books.get(number - 1);
        if (!book.isAvailable()) {
            System.out.println("This book is already with " + book.getBorrower() + ".");
            return;
        }

        System.out.print("Borrower name: ");
        String borrower = scanner.nextLine();

        System.out.print("Due date (yyyy-mm-dd): ");
        String dueDate = scanner.nextLine();

        book.lendTo(borrower, dueDate);
        System.out.println(book.getTitle() + " lent to " + borrower + ".");
    }

    // take a book back from a friend
    private static void returnBook() {
        showBooks();
        if (books.isEmpty()) {
            return;
        }

        int number = readInt("Which book number? ");
        if (number < 1 || number > books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book book = books.get(number - 1);
        if (book.isAvailable()) {
            System.out.println("This book is already on your shelf.");
            return;
        }

        book.returnBook();
        System.out.println(book.getTitle() + " is back on your shelf.");
    }

    // show books that are past their due date
    private static void showOverdueBooks() {
        LocalDate today = LocalDate.now();
        boolean found = false;

        System.out.println("\n--- Overdue Books ---");
        for (Book book : books) {
            if (book.isAvailable()) {
                continue;
            }
            try {
                LocalDate dueDate = LocalDate.parse(book.getDueDate());
                if (dueDate.isBefore(today)) {
                    System.out.println(book.getTitle() + " by " + book.getAuthor()
                            + " - with " + book.getBorrower() + " (due " + dueDate + ")");
                    found = true;
                }
            } catch (Exception e) {
                // skip books with an invalid due date
            }
        }

        if (!found) {
            System.out.println("No overdue books. Nice!");
        }
    }

    // sort the shelf by title, then show it
    private static void sortBooksByTitle() {
        if (books.isEmpty()) {
            System.out.println("Your shelf is empty. Add a book first.");
            return;
        }

        books.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
        System.out.println("Books sorted by title.");
        showBooks();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
