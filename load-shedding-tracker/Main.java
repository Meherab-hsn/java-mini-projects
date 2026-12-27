import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
                    showDailyTotal();
                    break;
                case 4:
                    showWeeklyTotal();
                    break;
                case 5:
                    showWorstDay();
                    break;
                case 6:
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
        System.out.println("3. Daily total");
        System.out.println("4. Weekly total");
        System.out.println("5. Worst day");
        System.out.println("6. Exit");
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

    // total load shedding on one day
    private static void showDailyTotal() {
        System.out.print("Date (yyyy-mm-dd): ");
        String date = scanner.nextLine();

        long totalMinutes = 0;
        for (Outage outage : outages) {
            if (outage.getDate().equals(date)) {
                totalMinutes += outage.getDurationMinutes();
            }
        }
        System.out.println("Total on " + date + ": " + formatDuration(totalMinutes));
    }

    // total load shedding in the 7 days from a start date
    private static void showWeeklyTotal() {
        System.out.print("Week start date (yyyy-mm-dd): ");
        String input = scanner.nextLine();

        try {
            LocalDate start = LocalDate.parse(input);
            LocalDate end = start.plusDays(7);

            long totalMinutes = 0;
            for (Outage outage : outages) {
                LocalDate date = LocalDate.parse(outage.getDate());
                if (!date.isBefore(start) && date.isBefore(end)) {
                    totalMinutes += outage.getDurationMinutes();
                }
            }
            System.out.println("Total from " + start + " to " + end.minusDays(1)
                    + ": " + formatDuration(totalMinutes));
        } catch (DateTimeParseException e) {
            System.out.println("Please use yyyy-mm-dd format.");
        }
    }

    // the day with the most load shedding in total
    private static void showWorstDay() {
        if (outages.isEmpty()) {
            System.out.println("No outage recorded yet.");
            return;
        }

        String worstDate = "";
        long worstMinutes = -1;
        int worstCount = 0;

        for (Outage outage : outages) {
            String date = outage.getDate();
            long totalMinutes = 0;
            int count = 0;

            // add up every outage on this date
            for (Outage other : outages) {
                if (other.getDate().equals(date)) {
                    totalMinutes += other.getDurationMinutes();
                    count++;
                }
            }

            if (totalMinutes > worstMinutes) {
                worstDate = date;
                worstMinutes = totalMinutes;
                worstCount = count;
            }
        }

        System.out.println("Worst day: " + worstDate);
        System.out.println("Total load shedding: " + formatDuration(worstMinutes));
        System.out.println("Outages that day: " + worstCount);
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
