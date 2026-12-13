package example;

public class Library {

    private String title;
    private String author;
    private boolean isBorrowed;

    public Library(String title, String author) {
        this.author = author;
        this.title = title;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrowBook() {
        if (isBorrowed) {
            System.out.println("Warning: '" + title + "' is already borrowed.");
        } else {
            isBorrowed = true;
            System.out.println("'" + title + "' has been borrowed successfully.");
        }
    }

    public void returnBook() {
        if (!isBorrowed) {
            System.out.println("Warning: '" + title + "' is already in the library.");
        } else {
            isBorrowed = false;
            System.out.println("'" + title + "' has been returned successfully.");
        }
        

    }
    @Override
public String toString() {
    String status = isBorrowed ? "Borrowed" : "Available";
    return "Library{title='" + title + "', author='" + author + "', status=" + status + "}";
}
}
