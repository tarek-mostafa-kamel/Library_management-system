package library.singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static final String DB_URL = "jdbc:sqlite:library.db";
    private static DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
        openConnection();
        initializeSchema();
        Logger.getInstance().info("Database schema initialized.");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                openConnection();
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to check SQLite connection.", ex);
        }
        return connection;
    }

    public void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    Logger.getInstance().info("Database connection closed.");
                }
            } catch (SQLException ex) {
                throw new IllegalStateException("Failed to close SQLite connection.", ex);
            }
        }
    }

    private void openConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            this.connection = DriverManager.getConnection(DB_URL);
            Logger.getInstance().info("Connected to SQLite database.");
        } catch (ClassNotFoundException ex) {
            throw new IllegalStateException("SQLite JDBC driver not found.", ex);
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to connect to SQLite database.", ex);
        }
    }

    private void initializeSchema() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users ("
                + "user_id INTEGER PRIMARY KEY, "
                + "username TEXT NOT NULL UNIQUE, "
                + "password TEXT NOT NULL, "
                + "role TEXT NOT NULL"
                + ");";

        String createItemsTable = "CREATE TABLE IF NOT EXISTS library_items ("
                + "copy_id TEXT PRIMARY KEY, "
                + "item_type TEXT NOT NULL, "
                + "title TEXT NOT NULL, "
                + "category TEXT NOT NULL, "
                + "is_available INTEGER NOT NULL DEFAULT 1, "
                + "book_id INTEGER, "
                + "author TEXT"
                + ");";

        String createBorrowRecordsTable = "CREATE TABLE IF NOT EXISTS borrow_records ("
                + "record_id INTEGER PRIMARY KEY, "
                + "item_copy_id TEXT NOT NULL, "
                + "member_id INTEGER NOT NULL, "
                + "due_day INTEGER NOT NULL, "
                + "return_day INTEGER, "
                + "is_returned INTEGER NOT NULL DEFAULT 0, "
                + "late_fee REAL NOT NULL DEFAULT 0"
                + ");";

        try (Statement stmt = getConnection().createStatement()) {
            stmt.execute(createUsersTable);
            stmt.execute(createItemsTable);
            stmt.execute(createBorrowRecordsTable);
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to initialize SQLite schema.", ex);
        }
    }
}
