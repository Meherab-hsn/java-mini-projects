// basic info of a mess member
public class Member {
    private String name;
    private double totalMeals;
    private double totalPaid;

    public Member(String name) {
        this.name = name;
        this.totalMeals = 0;
        this.totalPaid = 0;
    }

    public String getName() {
        return name;
    }

    public double getTotalMeals() {
        return totalMeals;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void addMeals(double meals) {
        totalMeals += meals;
    }

    // money this member gave for bazar
    public void addPayment(double amount) {
        totalPaid += amount;
    }
}
