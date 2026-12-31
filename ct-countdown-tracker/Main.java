import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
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
                    markDone();
                    break;
                case 4:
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
        System.out.println("3. Mark a deadline as done");
        System.out.println("4. Exit");
    }

    // add one CT, assignment or lab deadline
    private static void addDeadline() {
        System.out.print("Title (e.g. CSE355 CT-2): ");
        String title = scanner.nextLine();

        System.out.print("Type (CT / Assignment / Lab): ");
        String type = scanner.nextLine();

        System.out.print("Date (yyyy-mm-dd): ");
        String dateText = scanner.nextLine();

        try {
            LocalDate date = LocalDate.parse(dateText);
            deadlines.add(new Deadline(title, type, date));
            System.out.println("Deadline added: " + title);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use yyyy-mm-dd.");
        }
    }

    // show every deadline I saved
    private static void showDeadlines() {
        if (deadlines.isEmpty()) {
            System.out.println("No deadline saved yet.");
            return;
        }

        // nearest deadline first
        deadlines.sort(Comparator.comparing(Deadline::getDate));

        System.out.println("\nTitle | Type | Date | Days left");
        for (int i = 0; i < deadlines.size(); i++) {
            Deadline deadline = deadlines.get(i);
            long daysLeft = deadline.daysLeft();

            String daysText;
            if (daysLeft > 1) {
                daysText = daysLeft + " days left";
            } else if (daysLeft == 1) {
                daysText = "1 day left";
            } else if (daysLeft == 0) {
                daysText = "today";
            } else {
                daysText = Math.abs(daysLeft) + " days ago";
            }

            // warn when a deadline is very close
            String status = deadline.isDone() ? " [done]" : "";
            String warning = "";
            if (!deadline.isDone() && daysLeft >= 0 && daysLeft <= 2) {
                warning = "  <-- urgent, start now!";
            }

            System.out.println((i + 1) + ". " + deadline.getTitle()
                    + " | " + deadline.getType()
                    + " | " + deadline.getDate()
                    + " | " + daysText + status + warning);
        }
    }

    // mark one deadline as done by its number in the list
    private static void markDone() {
        if (deadlines.isEmpty()) {
            System.out.println("No deadline saved yet.");
            return;
        }

        showDeadlines();
        int number = readInt("Enter deadline number: ");

        if (number < 1 || number > deadlines.size()) {
            System.out.println("Invalid number.");
            return;
        }

        Deadline deadline = deadlines.get(number - 1);
        deadline.markDone();
        System.out.println("Marked as done: " + deadline.getTitle());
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
