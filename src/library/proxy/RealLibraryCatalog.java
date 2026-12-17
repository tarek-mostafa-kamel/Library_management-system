package library.proxy;

import java.util.List;
import java.util.Objects;
import library.model.LibraryItem;
import library.singleton.LibraryDataStore_singelton;

public final class RealLibraryCatalog implements LibraryCatalog {
    private final LibraryDataStore_singelton store =
            LibraryDataStore_singelton.getInstance();

    @Override
    public void addItem(LibraryItem item) {
        store.addItem(Objects.requireNonNull(item, "item"));
    }

    @Override
    public List<LibraryItem> getItems() {
        return store.getAllItems();
    }

    @Override
    public void showItems() {
        store.showItems();
    }
}
