public class Main {

    public static void main(String[] args) {

    /*  singelton test
    LibraryDataStore_singelton store1 =
                LibraryDataStore_singelton.getInstance();

        LibraryDataStore_singelton store2 =
                LibraryDataStore_singelton.getInstance();

        Book book = new Book(
                "Java Basics",
                1,
                "Ahmed",
                "Programming"
        );

        store1.addBook(book);

        store2.showBooks();

        System.out.println(store1 != store2);
    }
        */
    
/*   Factory test
        USER user1 = UserFactory.createUser(
            "member", "Ahmed", "123", 1
        );

        USER user2 = UserFactory.createUser(
            "librarian", "Ali", "456", 2
        );

        USER user3 = UserFactory.createUser(
            "admin", "Omar", "789", 3
        );

        System.out.println(user1.getRole());
        System.out.println(user2.getRole());
        System.out.println(user3.getRole());
        */

    /*  Prototype test
        ItemRegistry registry = new ItemRegistry();

        Book bookTemplate = new Book("Java Basics", 1, "Ahmed", "Programming");
        bookTemplate.addKeyword("OOP");
        registry.register("java-book", bookTemplate);

        Magazine magazineTemplate = new Magazine(
                "Tech Today", "Technology", 42, "Campus Press");
        registry.register("tech-today", magazineTemplate);

        DVD dvdTemplate = new DVD("Inception", "Movies", "Christopher Nolan", 148);
        registry.register("inception", dvdTemplate);

        Book copy1 = (Book) registry.getItem("java-book");
        Book copy2 = (Book) registry.getItem("java-book");
        copy2.addKeyword("Patterns");

        LibraryDataStore_singelton store = LibraryDataStore_singelton.getInstance();
        store.addItem(copy1);
        store.addItem(copy2);
        store.addItem(registry.getItem("tech-today"));
        store.addItem(registry.getItem("inception"));

        System.out.println(copy1.getCopyId());
        System.out.println(copy2.getCopyId());
        System.out.println(copy1.getKeywords());
        System.out.println(copy2.getKeywords());
        System.out.println(bookTemplate.getKeywords());
        store.showItems();
        */
    
    LateFeeCalculator baseCalculator =
        new DefaultLateFeeCalculator();

    LateFeeCalculator decoratedCalculator =
        new AdditionalLateFeeDecorator(baseCalculator, 10);

    System.out.println(decoratedCalculator.calculateLateFee(3));
    System.out.println(decoratedCalculator.calculateLateFee(0));
    
    Book borrowedBook =
        new Book("Java Basics", 1, "Ahmed", "Programming");

Member borrower =
        new Member("Ahmed", "123", 1);

BorrowRecord borrowRecord = new BorrowRecord(
        1,
        borrowedBook,
        borrower,
        10,
        new DefaultOverdueCalculator(),
        decoratedCalculator
);

borrowRecord.returnBook(13);

System.out.println(borrowRecord.getLateFee());

    // Protection Proxy demo
    LibraryDatabaseProxy.demo();
    
    }
}
