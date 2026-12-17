package library.factory;

import library.model.ArtificialIntelligenceBook;
import library.model.Book;
import library.model.ManagementBook;
import library.model.SoftwareEngineeringBook;
import library.singleton.Logger;

public class BookFactory {

    public static Book createBook(String category, String title, int bookId, String author) {
        if (category == null) {
            Logger.getInstance().warn("Attempted to create book with null category.");
            throw new IllegalArgumentException("Book category must not be null.");
        }

        String normalized = category.trim().toLowerCase();
        Book book;

        switch (normalized) {
            case "software engineering":
            case "se":
                book = new SoftwareEngineeringBook(title, bookId, author);
                break;
            case "management":
                book = new ManagementBook(title, bookId, author);
                break;
            case "artificial intelligence":
            case "ai":
                book = new ArtificialIntelligenceBook(title, bookId, author);
                break;
            default:
                Logger.getInstance().warn("Unknown book category requested: " + category);
                throw new IllegalArgumentException("Unknown book category: " + category);
        }

        Logger.getInstance().info("Created " + book.getCategory() + " book: " + title);
        return book;
    }
}
