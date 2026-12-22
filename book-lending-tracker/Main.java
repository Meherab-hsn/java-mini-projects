import java.util.ArrayList;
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
        System.out.println("4. Exit");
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
