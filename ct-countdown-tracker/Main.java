import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Deadline> deadlines = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addDeadline();
                    break;
                case 2:
                    showDeadlines();
                    break;
                case 3:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- CT & Assignment Countdown ---");
        System.out.println("1. Add a deadline");
        System.out.println("2. Show all deadlines");
        System.out.println("3. Exit");
    }

    // add one CT, assignment or lab deadline
    private static void addDeadline() {
        System.out.print("Title (e.g. CSE355 CT-2): ");
        String title = scanner.nextLine();

        System.out.print("Type (CT / Assignment / Lab): ");
        String type = scanner.nextLine();

        System.out.print("Date (yyyy-mm-dd): ");
        String date = scanner.nextLine();

        deadlines.add(new Deadline(title, type, date));
        System.out.println("Deadline added: " + title);
    }

    // show every deadline I saved
    private static void showDeadlines() {
        if (deadlines.isEmpty()) {
            System.out.println("No deadline saved yet.");
            return;
        }

        System.out.println("\nTitle | Type | Date");
        for (int i = 0; i < deadlines.size(); i++) {
            Deadline deadline = deadlines.get(i);
            System.out.println((i + 1) + ". " + deadline.getTitle()
                    + " | " + deadline.getType()
                    + " | " + deadline.getDate());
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
