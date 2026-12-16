import java.util.Objects;

// Subject shared by the real catalog and its protection proxy.
interface LibraryCatalog {
    void addItem(LibraryItem item);
    void showItems();
}

final class RealLibraryCatalog implements LibraryCatalog {
    private final LibraryDataStore_singelton store =
            LibraryDataStore_singelton.getInstance();

    @Override
    public void addItem(LibraryItem item) {
        store.addItem(Objects.requireNonNull(item, "item"));
    }

    @Override
    public void showItems() {
        store.showItems();
    }
}

// Pass the current user to this proxy when opening the catalog.
public final class LibraryDatabaseProxy implements LibraryCatalog {
    private final USER user;
    private final LibraryCatalog catalog;

    public LibraryDatabaseProxy(USER user) {
        this.user = Objects.requireNonNull(user, "user");
        this.catalog = new RealLibraryCatalog();
    }

    @Override
    public void addItem(LibraryItem item) {
        if (!(user instanceof Admin || user instanceof Librarian)) {
            Logger.getInstance().warn("Access denied for user " + user.getUsername() + " (" + user.getRole() + ") on addItem.");
            throw new SecurityException("Only admins and librarians can add items.");
        }
        Logger.getInstance().info("Access granted for user " + user.getUsername() + " (" + user.getRole() + ") on addItem.");
        catalog.addItem(item);
    }

    @Override
    public void showItems() {
        catalog.showItems();
    }

    // Run separately with java LibraryDatabaseProxy or call demo() from Main.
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

        System.out.println("Items visible to the member:");
        memberCatalog.showItems();
    }
}
