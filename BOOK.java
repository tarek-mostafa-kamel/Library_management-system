public class BOOK {
    private String title;
    private int bookId;
    private String author;
    private String category;
    private boolean isAvailable;

    public BOOK(String title, int bookId, String author, String category) {
        this.title = title;
        this.bookId = bookId;
        this.author = author;
        this.category = category;
        this.isAvailable = true; // By default, the book is available
    }
public String getTitle() {
        return title;
    }

    public int getBookId() {
        return bookId;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

}