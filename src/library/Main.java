package library;

import library.calculator.AdditionalLateFeeDecorator;
import library.calculator.DefaultLateFeeCalculator;
import library.calculator.DefaultOverdueCalculator;
import library.calculator.LateFeeCalculator;
import library.factory.BookFactory;
import library.factory.UserFactory;
import library.model.Book;
import library.model.BorrowRecord;
import library.model.LibraryItem;
import library.model.Member;
import library.model.USER;
import library.proxy.LibraryCatalog;
import library.proxy.LibraryDatabaseProxy;
import library.singleton.DatabaseConnection;
import library.singleton.LibraryDataStore_singelton;
import library.singleton.Logger;
import javax.swing.SwingUtilities;

public class Main {

public static void main(String[] args) {

        // Logger logger1 = Logger.getInstance();
        // Logger logger2 = Logger.getInstance();
        // System.out.println("Same Logger instance: " + (logger1 == logger2));

        // DatabaseConnection db1 = DatabaseConnection.getInstance();
        // DatabaseConnection db2 = DatabaseConnection.getInstance();
        // System.out.println("Same DatabaseConnection instance: " + (db1 == db2));

        // LibraryDataStore_singelton store = LibraryDataStore_singelton.getInstance();

        // Member borrower = (Member) UserFactory.createUser("member", "Ahmed", "123", 1);
        // USER librarian = UserFactory.createUser("librarian", "Ali", "456", 2);
        // USER admin = UserFactory.createUser("admin", "Omar", "789", 3);

        // store.saveUser(borrower);
        // store.saveUser(librarian);
        // store.saveUser(admin);

        // Book borrowedBook = BookFactory.createBook(
        //         "Software Engineering", "Clean Architecture", 1, "Robert Martin"
        // );
        // Book managementBook = BookFactory.createBook(
        //         "Management", "The Mythical Man-Month", 2, "Frederick Brooks"
        // );
        // Book aiBook = BookFactory.createBook(
        //         "Artificial Intelligence", "AI: A Modern Approach", 3, "Stuart Russell"
        // );

        // LibraryCatalog staffCatalog = new LibraryDatabaseProxy(librarian);
        // staffCatalog.addItem(borrowedBook);
        // staffCatalog.addItem(managementBook);
        // staffCatalog.addItem(aiBook);

        // LateFeeCalculator baseCalculator = new DefaultLateFeeCalculator();
        // LateFeeCalculator decoratedCalculator =
        //         new AdditionalLateFeeDecorator(baseCalculator, 10);

        // System.out.println(decoratedCalculator.calculateLateFee(3));
        // System.out.println(decoratedCalculator.calculateLateFee(0));

        // BorrowRecord borrowRecord = new BorrowRecord(
        //         store.nextBorrowRecordId(),
        //         borrowedBook,
        //         borrower,
        //         10,
        //         new DefaultOverdueCalculator(),
        //         decoratedCalculator
        // );
        // store.saveBorrowRecord(borrowRecord);

        // borrowRecord.returnBook(13);
        // store.updateBorrowReturn(borrowRecord);
        // System.out.println(borrowRecord.getLateFee());

        // System.out.println("\n--- Catalog Items via Member Proxy ---");
        // LibraryCatalog memberCatalog = new LibraryDatabaseProxy(borrower);
        // for (LibraryItem item : memberCatalog.getItems()) {
        // System.out.println(item.getCategory() + " | " + item + " | Available: " + item.getIsAvailable());
        // }

        // System.out.println("\n--- Borrow Records in SQLite ---");
        // for (String summary : store.getBorrowRecordSummaries()) {
        // System.out.println(summary);
        // }

        // // Protection Proxy demo
        // LibraryDatabaseProxy.demo();

        // System.out.println("\n--- Application Log Count: " + logger1.getLogs().size() + " ---");

        // db1.closeConnection();
                SwingUtilities.invokeLater(() -> {
                LibraryGUI gui = new LibraryGUI();
                gui.setVisible(true);
        });
}
}

