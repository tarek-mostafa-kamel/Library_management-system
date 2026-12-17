package library.singleton;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import library.model.ArtificialIntelligenceBook;
import library.model.Book;
import library.model.BorrowRecord;
import library.model.DVD;
import library.model.LibraryItem;
import library.model.Magazine;
import library.model.ManagementBook;
import library.model.SoftwareEngineeringBook;
import library.model.USER;

public class LibraryDataStore_singelton {

    private static LibraryDataStore_singelton instance;
    private final DatabaseConnection dbConnection;

    private LibraryDataStore_singelton() {
        this.dbConnection = DatabaseConnection.getInstance();
    }

    public static synchronized LibraryDataStore_singelton getInstance() {
        if (instance == null) {
            instance = new LibraryDataStore_singelton();
        }
        return instance;
    }

    public void addBook(Book book) {
        addItem(book);
    }

    public void addItem(LibraryItem item) {
        String sql = "INSERT INTO library_items "
                + "(copy_id, item_type, title, category, is_available, book_id, author) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?);";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, item.getCopyId());
            stmt.setString(2, item.getType());
            stmt.setString(3, item.getTitle());
            stmt.setString(4, item.getCategory());
            stmt.setInt(5, item.getIsAvailable() ? 1 : 0);
            if (item instanceof Book) {
                Book book = (Book) item;
                stmt.setInt(6, book.getBookId());
                stmt.setString(7, book.getAuthor());
            } else {
                stmt.setNull(6, Types.INTEGER);
                stmt.setNull(7, Types.VARCHAR);
            }
            if (stmt.executeUpdate() != 1) {
                throw new IllegalStateException("Library item was not saved.");
            }
            Logger.getInstance().info("Saved item: " + item.getTitle() + " (" + item.getCopyId() + ")");
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to save library item.", ex);
        }
    }

    public void updateItemAvailability(String copyId, boolean available) {
        String sql = "UPDATE library_items SET is_available = ? WHERE copy_id = ?;";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, available ? 1 : 0);
            stmt.setString(2, copyId);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to update item availability.", ex);
        }
    }

    public void saveUser(USER user) {
        String sql = "INSERT OR IGNORE INTO users (user_id, username, password, role) "
                + "VALUES (?, ?, ?, ?);";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, user.getUserId());
            stmt.setString(2, user.getUsername());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole());
            stmt.executeUpdate();
            Logger.getInstance().info("Saved user: " + user.getUsername() + " (" + user.getRole() + ")");
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to save user.", ex);
        }
    }

    public int nextBorrowRecordId() {
        String sql = "SELECT COALESCE(MAX(record_id), 0) + 1 FROM borrow_records";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (!rs.next()) {
                throw new IllegalStateException("Missing next borrow record ID.");
            }
            return Math.toIntExact(rs.getLong(1));
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to get next borrow record ID.", ex);
        }
    }

    public void saveBorrowRecord(BorrowRecord record) {
        String sql = "INSERT INTO borrow_records "
                + "(record_id, item_copy_id, member_id, due_day, is_returned, late_fee) "
                + "VALUES (?, ?, ?, ?, 0, 0);";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, record.getRecordId());
            stmt.setString(2, record.getBook().getCopyId());
            stmt.setInt(3, record.getMember().getUserId());
            stmt.setInt(4, record.getDueDay());
            stmt.executeUpdate();
            updateItemAvailability(record.getBook().getCopyId(), record.getBook().getIsAvailable());
            Logger.getInstance().info("Saved borrow record #" + record.getRecordId());
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to save borrow record.", ex);
        }
    }

    public void updateBorrowReturn(BorrowRecord record) {
        String sql = "UPDATE borrow_records SET return_day = ?, is_returned = 1, late_fee = ? "
                + "WHERE record_id = ?;";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, record.getReturnDay());
            stmt.setDouble(2, record.getLateFee());
            stmt.setInt(3, record.getRecordId());
            stmt.executeUpdate();
            updateItemAvailability(record.getBook().getCopyId(), record.getBook().getIsAvailable());
            Logger.getInstance().info("Updated return for borrow record #" + record.getRecordId());
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to update borrow record.", ex);
        }
    }

    public void showBooks() {
        String sql = "SELECT title FROM library_items WHERE item_type = 'Book' ORDER BY copy_id;";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString("title"));
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to load books.", ex);
        }
    }

    public void showItems() {
        String sql = "SELECT item_type, title, copy_id FROM library_items ORDER BY copy_id;";
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getString("item_type") + " | "
                        + rs.getString("title") + " | "
                        + rs.getString("copy_id")
                );
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to load library items.", ex);
        }
    }

    public List<String> getBorrowRecordSummaries() {
        String sql = "SELECT br.record_id, li.title, br.item_copy_id, u.username, "
                + "br.due_day, br.return_day, br.is_returned, br.late_fee "
                + "FROM borrow_records br "
                + "JOIN library_items li ON br.item_copy_id = li.copy_id "
                + "JOIN users u ON br.member_id = u.user_id "
                + "ORDER BY br.record_id;";
        List<String> summaries = new ArrayList<String>();
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                boolean returned = rs.getInt("is_returned") == 1;
                String status = returned
                        ? ("Returned day " + rs.getInt("return_day") + ", Late Fee: " + rs.getDouble("late_fee"))
                        : "Borrowed (Not Returned)";
                summaries.add("Record #" + rs.getInt("record_id")
                        + " | " + rs.getString("title") + " (" + rs.getString("item_copy_id") + ")"
                        + " | Member: " + rs.getString("username")
                        + " | Due Day: " + rs.getInt("due_day")
                        + " | " + status);
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to read borrow records.", ex);
        }
        return summaries;
    }

    public List<LibraryItem> getAllItems() {
        String sql = "SELECT copy_id, item_type, title, category, is_available, book_id, author "
                + "FROM library_items ORDER BY title, copy_id;";
        List<LibraryItem> items = new ArrayList<LibraryItem>();
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String copyId = rs.getString("copy_id");
                String itemType = rs.getString("item_type");
                String title = rs.getString("title");
                String category = rs.getString("category");
                boolean isAvailable = rs.getInt("is_available") == 1;

                LibraryItem item;
                if ("Book".equalsIgnoreCase(itemType)) {
                    int bookId = rs.getInt("book_id");
                    String author = rs.getString("author");
                    item = createBookByCategory(category, title, bookId, author);
                } else if ("DVD".equalsIgnoreCase(itemType)) {
                    item = new DVD(title, category, "", 0);
                } else if ("Magazine".equalsIgnoreCase(itemType)) {
                    item = new Magazine(title, category, 0, "");
                } else {
                    continue;
                }
                item.restorePersistedState(copyId, isAvailable);
                items.add(item);
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to load library items.", ex);
        }
        return items;
    }

    private Book createBookByCategory(String category, String title, int bookId, String author) {
        if ("Software Engineering".equalsIgnoreCase(category)) {
            return new SoftwareEngineeringBook(title, bookId, author);
        } else if ("Management".equalsIgnoreCase(category)) {
            return new ManagementBook(title, bookId, author);
        } else if ("Artificial Intelligence".equalsIgnoreCase(category)) {
            return new ArtificialIntelligenceBook(title, bookId, author);
        }
        return new Book(title, bookId, author, category);
    }
}
