import java.time.Duration;
import java.time.LocalTime;

public class Outage {
    private String date;
    private String startTime;
    private String endTime;

    public Outage(String date, String startTime, String endTime) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    // how long the power was gone, in minutes
    public long getDurationMinutes() {
        LocalTime start = LocalTime.parse(startTime);
        LocalTime end = LocalTime.parse(endTime);
        long minutes = Duration.between(start, end).toMinutes();

        // power came back after midnight
        if (minutes < 0) {
            minutes += 24 * 60;
        }
        return minutes;
    }
}
