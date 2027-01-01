import java.time.LocalDate;

public class WorkoutSet {
    private String exercise;
    private double weightKg;
    private int reps;
    private LocalDate date;

    public WorkoutSet(String exercise, double weightKg, int reps, LocalDate date) {
        this.exercise = exercise;
        this.weightKg = weightKg;
        this.reps = reps;
        this.date = date;
    }

    public String getExercise() {
        return exercise;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public int getReps() {
        return reps;
    }

    public LocalDate getDate() {
        return date;
    }
}
