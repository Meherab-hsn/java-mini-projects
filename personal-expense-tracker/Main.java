import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    // all expenses will be stored here
    private static ArrayList<Expense> expenses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        loadExpenses();
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    showExpenses();
                    break;
                case 3:
                    showTotal();
                    break;
                case 4:
                    showCategorySummary();
                    break;
                case 5:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--- Personal Expense Tracker ---");
        System.out.println("1. Add expense");
        System.out.println("2. Show all expenses");
        System.out.println("3. Show total expense");
        System.out.println("4. Show category summary");
        System.out.println("5. Exit");
    }

    // add a new expense
    private static void addExpense() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter category (Food, Transport, Study, Other): ");
        String category = scanner.nextLine().trim();

        double amount = readDouble("Enter amount (BDT): ");
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();

        expenses.add(new Expense(title, category, amount, date));
        saveExpenses();
        System.out.println("Expense added successfully.");
    }

    // show the expense list
    private static void showExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses added yet.");
            return;
        }

        System.out.println("\n--- All Expenses ---");
        for (Expense expense : expenses) {
            System.out.printf("%s | %s | %.2f BDT | %s%n",
                    expense.getDate(), expense.getTitle(),
                    expense.getAmount(), expense.getCategory());
        }
    }

    // calculate the total expense
    private static void showTotal() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.printf("Total expense: %.2f BDT%n", total);
    }

    // total expense for each category
    private static void showCategorySummary() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses added yet.");
            return;
        }

        HashMap<String, Double> categoryTotals = new HashMap<>();

        for (Expense expense : expenses) {
            String category = expense.getCategory();
            double currentTotal = categoryTotals.getOrDefault(category, 0.0);
            categoryTotals.put(category, currentTotal + expense.getAmount());
        }

        System.out.println("\n--- Category Summary ---");
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            System.out.printf("%s: %.2f BDT%n", entry.getKey(), entry.getValue());
        }
    }

    // save all expenses to a file
    private static void saveExpenses() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            for (Expense expense : expenses) {
                writer.write(expense.getTitle() + "|" + expense.getCategory()
                        + "|" + expense.getAmount() + "|" + expense.getDate() + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save expenses.");
        }
    }

    // load saved expenses when the program starts
    private static void loadExpenses() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return;
            }

            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split("\\|");
                if (parts.length == 4) {
                    expenses.add(new Expense(parts[0], parts[1],
                            Double.parseDouble(parts[2]), parts[3]));
                }
            }
            fileScanner.close();
        } catch (IOException e) {
            System.out.println("Could not load expenses.");
        }
    }

    private static int readInt(String message) {
        System.out.print(message);
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String message) {
        System.out.print(message);
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
