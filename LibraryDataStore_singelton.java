
import java.util.ArrayList;

public class LibraryDataStore_singelton {

    private static LibraryDataStore_singelton instance;

    private ArrayList<Book> books;
    private ArrayList<LibraryItem> items;

    private LibraryDataStore_singelton() {
        books = new ArrayList<Book>();
        items = new ArrayList<LibraryItem>();
    }

    public static LibraryDataStore_singelton getInstance() {

        if (instance == null) {
            instance = new LibraryDataStore_singelton();
        }

        return instance;
    }

    public void addBook(Book book) {
        addItem(book);
    }

    public void addItem(LibraryItem item) {
        items.add(item);

        if (item instanceof Book) {
            books.add((Book) item);
        }
    }

    public ArrayList<LibraryItem> getItems() {
        return new ArrayList<LibraryItem>(items);
    }

    public void showBooks() {

        for (Book book : books) {
            System.out.println(book.getTitle());
        }
    }

    public void showItems() {

        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }
}