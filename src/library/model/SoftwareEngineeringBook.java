package library.model;

public class SoftwareEngineeringBook extends Book {

    public SoftwareEngineeringBook(String title, int bookId, String author) {
        super(title, bookId, author, "Software Engineering");
    }

    protected SoftwareEngineeringBook(SoftwareEngineeringBook source) {
        super(source);
    }

    @Override
    public LibraryItem clone() {
        return new SoftwareEngineeringBook(this);
    }
}
