public class Book {
    private String title;
    private String author;
    private boolean available;
    private String borrower;
    private String dueDate;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
        this.borrower = "";
        this.dueDate = "";
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getBorrower() {
        return borrower;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void lendTo(String borrower, String dueDate) {
        this.available = false;
        this.borrower = borrower;
        this.dueDate = dueDate;
    }

    public void returnBook() {
        this.available = true;
        this.borrower = "";
        this.dueDate = "";
    }
}
