import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // all expenses will be stored here
    private static ArrayList<Expense> expenses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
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
        System.out.println("4. Exit");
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
