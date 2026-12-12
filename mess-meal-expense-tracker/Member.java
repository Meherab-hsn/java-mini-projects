// basic info of a mess member
public class Member {
    private String name;
    private double totalMeals;

    public Member(String name) {
        this.name = name;
        this.totalMeals = 0;
    }

    public String getName() {
        return name;
    }

    public double getTotalMeals() {
        return totalMeals;
    }

    public void addMeals(double meals) {
        totalMeals += meals;
    }
}
