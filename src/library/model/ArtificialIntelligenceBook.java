package library.model;

public class ArtificialIntelligenceBook extends Book {

    public ArtificialIntelligenceBook(String title, int bookId, String author) {
        super(title, bookId, author, "Artificial Intelligence");
    }

    protected ArtificialIntelligenceBook(ArtificialIntelligenceBook source) {
        super(source);
    }

    @Override
    public LibraryItem clone() {
        return new ArtificialIntelligenceBook(this);
    }
}
