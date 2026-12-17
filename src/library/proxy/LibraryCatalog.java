package library.proxy;

import java.util.List;
import library.model.LibraryItem;

public interface LibraryCatalog {
    void addItem(LibraryItem item);
    List<LibraryItem> getItems();
    void showItems();
}
