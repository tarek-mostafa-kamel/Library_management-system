package library.model;

public class Magazine extends LibraryItem {

    private int issueNumber;
    private String publisher;

    public Magazine(String title, String category, int issueNumber, String publisher) {
        super(title, category);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    private Magazine(Magazine source) {
        super(source);
        this.issueNumber = source.issueNumber;
        this.publisher = source.publisher;
    }

    @Override
    public LibraryItem clone() {
        return new Magazine(this);
    }

    @Override
    public String getType() {
        return "Magazine";
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }
}
