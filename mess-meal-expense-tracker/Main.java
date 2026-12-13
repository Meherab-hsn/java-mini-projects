import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // all members will be stored here
    private static ArrayList<Member> members = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    addMeals();
                    break;
                case 3:
                    showMembers();
                    break;
                case 4:
                    addBazar();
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
        System.out.println("\n--- Mess Meal Expense Tracker ---");
        System.out.println("1. Add member");
        System.out.println("2. Add meals");
        System.out.println("3. Show members");
        System.out.println("4. Add bazar expense");
        System.out.println("5. Exit");
    }

    // add a new member
    private static void addMember() {
        System.out.print("Enter member name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        if (findMember(name) != null) {
            System.out.println("This member already exists.");
            return;
        }

        members.add(new Member(name));
        System.out.println(name + " added successfully.");
    }

    // add meals for a member
    private static void addMeals() {
        Member member = askForMember();
        if (member == null) {
            return;
        }

        double meals = readDouble("Enter number of meals: ");
        if (meals <= 0) {
            System.out.println("Meals must be greater than 0.");
            return;
        }

        member.addMeals(meals);
        System.out.println("Meals added for " + member.getName() + ".");
    }

    // show the member list
    private static void showMembers() {
        if (members.isEmpty()) {
            System.out.println("No members added yet.");
            return;
        }

        System.out.println("\n--- Members ---");
        for (Member member : members) {
            System.out.printf("%s | Meals: %.1f | Paid: %.2f%n",
                    member.getName(), member.getTotalMeals(), member.getTotalPaid());
        }
    }

    // add bazar money paid by a member
    private static void addBazar() {
        Member member = askForMember();
        if (member == null) {
            return;
        }

        double amount = readDouble("Enter bazar amount: ");
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }

        member.addPayment(amount);
        System.out.println("Bazar added for " + member.getName() + ".");
    }

    private static Member askForMember() {
        if (members.isEmpty()) {
            System.out.println("Add a member first.");
            return null;
        }

        System.out.print("Enter member name: ");
        String name = scanner.nextLine().trim();
        Member member = findMember(name);

        if (member == null) {
            System.out.println("Member not found.");
        }

        return member;
    }

    // find a member by name
    private static Member findMember(String name) {
        for (Member member : members) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }

        return null;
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
