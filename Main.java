public class Main {

    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        System.out.println("Same Logger instance: " + (logger1 == logger2));

        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("Same DatabaseConnection instance: " + (db1 == db2));

        LibraryDataStore_singelton store = LibraryDataStore_singelton.getInstance();

        Member borrower = (Member) UserFactory.createUser("member", "Ahmed", "123", 1);
        USER librarian = UserFactory.createUser("librarian", "Ali", "456", 2);
        USER admin = UserFactory.createUser("admin", "Omar", "789", 3);

        store.saveUser(borrower);
        store.saveUser(librarian);
        store.saveUser(admin);

        Book borrowedBook = BookFactory.createBook(
                "Software Engineering", "Clean Architecture", 1, "Robert Martin"
        );
        Book managementBook = BookFactory.createBook(
                "Management", "The Mythical Man-Month", 2, "Frederick Brooks"
        );
        Book aiBook = BookFactory.createBook(
                "Artificial Intelligence", "AI: A Modern Approach", 3, "Stuart Russell"
        );

        store.addBook(borrowedBook);
        store.addBook(managementBook);
        store.addBook(aiBook);

        LateFeeCalculator baseCalculator = new DefaultLateFeeCalculator();
        LateFeeCalculator decoratedCalculator =
                new AdditionalLateFeeDecorator(baseCalculator, 10);

        System.out.println(decoratedCalculator.calculateLateFee(3));
        System.out.println(decoratedCalculator.calculateLateFee(0));

        BorrowRecord borrowRecord = new BorrowRecord(
                store.nextBorrowRecordId(),
                borrowedBook,
                borrower,
                10,
                new DefaultOverdueCalculator(),
                decoratedCalculator
        );
        store.saveBorrowRecord(borrowRecord);

        borrowRecord.returnBook(13);
        store.updateBorrowReturn(borrowRecord);
        System.out.println(borrowRecord.getLateFee());

        System.out.println("\n--- Books in SQLite ---");
        store.showBooks();

        System.out.println("\n--- Borrow Records in SQLite ---");
        for (String summary : store.getBorrowRecordSummaries()) {
            System.out.println(summary);
        }

        // Protection Proxy demo
        LibraryDatabaseProxy.demo();

        System.out.println("\n--- Application Log Count: " + logger1.getLogs().size() + " ---");

        db1.closeConnection();
    }
}
