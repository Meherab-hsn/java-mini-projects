import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Deadline {
    private String title;
    private String type;
    private LocalDate date;

    public Deadline(String title, String type, LocalDate date) {
        this.title = title;
        this.type = type;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public LocalDate getDate() {
        return date;
    }

    // days from today until the deadline
    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), date);
    }
}
