public class Deadline {
    private String title;
    private String type;
    private String date;

    public Deadline(String title, String type, String date) {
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

    public String getDate() {
        return date;
    }
}
