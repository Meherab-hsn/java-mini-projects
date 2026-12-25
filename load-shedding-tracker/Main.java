import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Outage> outages = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addOutage();
                    break;
                case 2:
                    showOutages();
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
        System.out.println("\n--- Load Shedding Tracker ---");
        System.out.println("1. Add an outage");
        System.out.println("2. Show all outages");
        System.out.println("3. Exit");
    }

    // add one load shedding record
    private static void addOutage() {
        System.out.print("Date (yyyy-mm-dd): ");
        String date = scanner.nextLine();

        System.out.print("Power went at (hh:mm): ");
        String startTime = scanner.nextLine();

        System.out.print("Power came back at (hh:mm): ");
        String endTime = scanner.nextLine();

        outages.add(new Outage(date, startTime, endTime));
        System.out.println("Outage added for " + date + ".");
    }

    // show every recorded outage
    private static void showOutages() {
        if (outages.isEmpty()) {
            System.out.println("No outage recorded yet.");
            return;
        }

        System.out.println("\nDate | Power went | Power back | Duration");
        for (int i = 0; i < outages.size(); i++) {
            Outage outage = outages.get(i);
            System.out.println((i + 1) + ". " + outage.getDate()
                    + " | " + outage.getStartTime()
                    + " | " + outage.getEndTime()
                    + " | " + formatDuration(outage.getDurationMinutes()));
        }
    }

    // show minutes as hours and minutes, like 1h 30m
    private static String formatDuration(long minutes) {
        return (minutes / 60) + "h " + (minutes % 60) + "m";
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
