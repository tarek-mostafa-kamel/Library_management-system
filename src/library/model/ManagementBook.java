package library.model;

public class ManagementBook extends Book {

    public ManagementBook(String title, int bookId, String author) {
        super(title, bookId, author, "Management");
    }

    protected ManagementBook(ManagementBook source) {
        super(source);
    }

    @Override
    public LibraryItem clone() {
        return new ManagementBook(this);
    }
}
