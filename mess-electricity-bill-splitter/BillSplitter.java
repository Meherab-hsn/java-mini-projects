import java.util.Scanner;

public class BillSplitter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total bill (taka): ");
        double totalBill = sc.nextDouble();

        System.out.print("Total units used: ");
        double totalUnits = sc.nextDouble();

        double perUnit = totalBill / totalUnits;
        System.out.printf("Per unit cost: %.2f taka%n", perUnit);

        System.out.print("How many rooms? ");
        int rooms = sc.nextInt();

        for (int i = 1; i <= rooms; i++) {
            System.out.print("Room " + i + " units: ");
            double units = sc.nextDouble();
            System.out.printf("Room %d pays: %.0f taka%n", i, units * perUnit);
        }
    }
}
