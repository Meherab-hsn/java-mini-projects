import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<WorkoutSet> sets = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addSet();
                    break;
                case 2:
                    listSets();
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
        System.out.println("\n--- Gym Progressive Overload Tracker ---");
        System.out.println("1. Add a set");
        System.out.println("2. List all sets");
        System.out.println("3. Exit");
    }

    // log one set from today's workout
    private static void addSet() {
        System.out.print("Exercise (e.g. Bench Press): ");
        String exercise = scanner.nextLine();

        double weightKg = readDouble("Weight (kg): ");
        int reps = readInt("Reps: ");

        System.out.print("Date (yyyy-mm-dd): ");
        String dateText = scanner.nextLine();

        try {
            LocalDate date = LocalDate.parse(dateText);
            sets.add(new WorkoutSet(exercise, weightKg, reps, date));
            System.out.println("Set added: " + exercise + " " + weightKg + " kg x " + reps);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use yyyy-mm-dd.");
        }
    }

    // show every logged set in the order it was added
    private static void listSets() {
        if (sets.isEmpty()) {
            System.out.println("No sets logged yet.");
            return;
        }

        System.out.println("\nLogged sets:");
        for (int i = 0; i < sets.size(); i++) {
            WorkoutSet set = sets.get(i);
            System.out.println((i + 1) + ". " + set.getDate() + " - " + set.getExercise()
                    + ": " + set.getWeightKg() + " kg x " + set.getReps());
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

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
