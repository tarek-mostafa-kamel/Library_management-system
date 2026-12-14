
import java.util.ArrayList;

public class LibraryDataStore_singelton {

    private static LibraryDataStore_singelton instance;

    private ArrayList<BOOK> books;

    private LibraryDataStore_singelton() {
        books = new ArrayList<>();
    }

    public static LibraryDataStore_singelton getInstance() {

        if (instance == null) {
            instance = new LibraryDataStore_singelton();
        }

        return instance;
    }

    public void addBook(BOOK book) {
        books.add(book);
    }

    public void showBooks() {

        for (BOOK book : books) {
            System.out.println(book.getTitle());
        }
    }
}