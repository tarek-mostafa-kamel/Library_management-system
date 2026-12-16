package library.proxy;

import library.model.LibraryItem;

public interface LibraryCatalog {
    void addItem(LibraryItem item);
    void showItems();
}
