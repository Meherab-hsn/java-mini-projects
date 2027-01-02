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
                    showBestSets();
                    break;
                case 4:
                    compareLatest();
                    break;
                case 5:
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
        System.out.println("3. Best set per exercise");
        System.out.println("4. Compare latest vs previous");
        System.out.println("5. Exit");
    }

    // log one set from today's workout
    private static void addSet() {
        String exercise = readExercise();
        double weightKg = readPositiveDouble("Weight (kg): ");
        int reps = readPositiveInt("Reps: ");
        LocalDate date = readDate();

        sets.add(new WorkoutSet(exercise, weightKg, reps, date));
        System.out.println("Set added: " + exercise + " " + weightKg + " kg x " + reps);
    }

    // exercise name cannot be blank
    private static String readExercise() {
        while (true) {
            System.out.print("Exercise (e.g. Bench Press): ");
            String exercise = scanner.nextLine().trim();
            if (!exercise.isEmpty()) {
                return exercise;
            }
            System.out.println("Exercise name cannot be empty.");
        }
    }

    // date must be valid and not in the future
    private static LocalDate readDate() {
        while (true) {
            System.out.print("Date (yyyy-mm-dd): ");
            String dateText = scanner.nextLine().trim();
            try {
                LocalDate date = LocalDate.parse(dateText);
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("Date cannot be in the future.");
                } else {
                    return date;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use yyyy-mm-dd.");
            }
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

    // heaviest set for each exercise, more reps wins a tie
    private static void showBestSets() {
        if (sets.isEmpty()) {
            System.out.println("No sets logged yet.");
            return;
        }

        System.out.println("\nBest set per exercise:");
        ArrayList<String> shown = new ArrayList<>();
        for (WorkoutSet set : sets) {
            if (shown.contains(set.getExercise().toLowerCase())) {
                continue;
            }
            shown.add(set.getExercise().toLowerCase());

            WorkoutSet best = set;
            for (WorkoutSet other : sets) {
                if (!other.getExercise().equalsIgnoreCase(set.getExercise())) {
                    continue;
                }
                if (other.getWeightKg() > best.getWeightKg()
                        || (other.getWeightKg() == best.getWeightKg()
                        && other.getReps() > best.getReps())) {
                    best = other;
                }
            }
            System.out.println(best.getExercise() + ": " + best.getWeightKg()
                    + " kg x " + best.getReps() + " (" + best.getDate() + ")");
        }
    }

    // latest set of an exercise vs the one before it
    private static void compareLatest() {
        if (sets.isEmpty()) {
            System.out.println("No sets logged yet.");
            return;
        }

        String exercise = readExercise();
        WorkoutSet latest = null;
        WorkoutSet previous = null;
        for (WorkoutSet set : sets) {
            if (set.getExercise().equalsIgnoreCase(exercise)) {
                previous = latest;
                latest = set;
            }
        }

        if (latest == null) {
            System.out.println("No sets found for " + exercise + ".");
            return;
        }
        if (previous == null) {
            System.out.println("Only one set logged for " + exercise + ", nothing to compare yet.");
            return;
        }

        System.out.println("\nPrevious: " + previous.getWeightKg() + " kg x "
                + previous.getReps() + " (" + previous.getDate() + ")");
        System.out.println("Latest:   " + latest.getWeightKg() + " kg x "
                + latest.getReps() + " (" + latest.getDate() + ")");

        // heavier weight counts first, then more reps at same weight
        if (latest.getWeightKg() > previous.getWeightKg()
                || (latest.getWeightKg() == previous.getWeightKg()
                && latest.getReps() > previous.getReps())) {
            System.out.println("Progress: up. Keep going.");
        } else if (latest.getWeightKg() == previous.getWeightKg()
                && latest.getReps() == previous.getReps()) {
            System.out.println("Progress: same as last time.");
        } else {
            System.out.println("Progress: down from last time.");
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

    // weight must be more than zero
    private static double readPositiveDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                double value = Double.parseDouble(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be more than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    // reps must be more than zero
    private static int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be more than 0.");
        }
    }
}
