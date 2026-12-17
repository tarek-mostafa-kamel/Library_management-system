package library.proxy;

import java.util.List;
import java.util.Objects;
import library.factory.UserFactory;
import library.model.Admin;
import library.model.Book;
import library.model.Librarian;
import library.model.LibraryItem;
import library.model.USER;
import library.singleton.Logger;

public final class LibraryDatabaseProxy implements LibraryCatalog {
    private final USER user;
    private LibraryCatalog catalog;

    public LibraryDatabaseProxy(USER user) {
        this.user = Objects.requireNonNull(user, "user");
    }

    private LibraryCatalog getCatalog() {
        if (catalog == null) {
            catalog = new RealLibraryCatalog();
        }
        return catalog;
    }

    @Override
    public void addItem(LibraryItem item) {
        if (!(user instanceof Admin || user instanceof Librarian)) {
            Logger.getInstance().warn("Access denied for user " + user.getUsername() + " (" + user.getRole() + ") on addItem.");
            throw new SecurityException("Only admins and librarians can add items.");
        }
        Logger.getInstance().info("Access granted for user " + user.getUsername() + " (" + user.getRole() + ") on addItem.");
        getCatalog().addItem(item);
    }

    @Override
    public List<LibraryItem> getItems() {
        return getCatalog().getItems();
    }

    @Override
    public void showItems() {
        getCatalog().showItems();
    }

    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        USER librarian = UserFactory.createUser("librarian", "Sara", "", 1);
        USER member = UserFactory.createUser("member", "Omar", "", 2);
        LibraryCatalog staffCatalog = new LibraryDatabaseProxy(librarian);
        LibraryCatalog memberCatalog = new LibraryDatabaseProxy(member);

        staffCatalog.addItem(new Book("Java Basics", 101, "Ahmed", "Programming"));
        System.out.println("Librarian added Java Basics.");

        try {
            memberCatalog.addItem(new Book("Restricted addition", 102, "Ali", "IT"));
            throw new AssertionError("Member was allowed to add an item.");
        } catch (SecurityException denied) {
            System.out.println("Member denied: " + denied.getMessage());
        }

        System.out.println("Items visible to the member: " + memberCatalog.getItems().size());
        memberCatalog.showItems();
    }
}
