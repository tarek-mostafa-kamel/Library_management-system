package library.model;

import java.util.ArrayList;

public class Book extends LibraryItem {

    private int bookId;
    private String author;
    private ArrayList<String> keywords;

    public Book(String title, int bookId, String author, String category) {
        super(title, category);
        this.bookId = bookId;
        this.author = author;
        this.keywords = new ArrayList<String>();
    }

    protected Book(Book source) {
        super(source);
        this.bookId = source.bookId;
        this.author = source.author;
        // Deep copy so a clone can change its keywords without affecting the template.
        this.keywords = new ArrayList<String>(source.keywords);
    }

    @Override
    public LibraryItem clone() {
        return new Book(this);
    }

    @Override
    public String getType() {
        return "Book";
    }

    public int getBookId() {
        return bookId;
    }

    public String getAuthor() {
        return author;
    }

    public void addKeyword(String keyword) {
        keywords.add(keyword);
    }

    public ArrayList<String> getKeywords() {
        return new ArrayList<String>(keywords);
    }
}
