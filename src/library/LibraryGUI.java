
package library;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import library.model.Book;
import library.model.LibraryItem;
import library.singleton.LibraryDataStore_singelton;

public class LibraryGUI extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private ArrayList<LibraryItem> items;

    private LibraryDataStore_singelton store;

    public LibraryGUI() {

        store = LibraryDataStore_singelton.getInstance();

        setTitle("Library Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {
            "Type", "Title", "Book ID",
            "Author", "Category", "Copy ID", "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addButton = new JButton("Add Book");
        JButton borrowButton = new JButton("Borrow / Return");

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        buttonPanel.add(addButton);
        buttonPanel.add(borrowButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });

        borrowButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                borrowOrReturn();
            }
        });

        refreshInventory();

        setVisible(true);
    }

    // Update table automatically
    private void refreshInventory() {

        model.setRowCount(0);

        items = new ArrayList<LibraryItem>(store.getAllItems());

        for (int i = 0; i < items.size(); i++) {

            LibraryItem item = items.get(i);

            String status;

            if (item.getIsAvailable()) {
                status = "Available";
            } else {
                status = "Borrowed";
            }

            Object[] row = {
                item.getType(),
                item.getTitle(),
                item instanceof Book ? ((Book) item).getBookId() : "",
                item instanceof Book ? ((Book) item).getAuthor() : "",
                item.getCategory(),
                item.getCopyId(),
                status
            };

            model.addRow(row);
        }
    }

    // Borrow or return book
    private void borrowOrReturn() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book first");
            return;
        }

        LibraryItem item = items.get(selectedRow);

        boolean newStatus = !item.getIsAvailable();

        store.updateItemAvailability(item.getCopyId(), newStatus);

        refreshInventory();

        JOptionPane.showMessageDialog(this, "Book status updated");
    }

    // Add new book
    private void addBook() {

        String title = JOptionPane.showInputDialog(this, "Enter book title:");

        if (title == null || title.trim().isEmpty()) {
            return;
        }

        String bookIdText = JOptionPane.showInputDialog(this, "Enter book ID:");

        if (bookIdText == null || bookIdText.trim().isEmpty()) {
            return;
        }

        int bookId;

        try {
            bookId = Integer.parseInt(bookIdText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Book ID must be a number");
            return;
        }

        String author = JOptionPane.showInputDialog(this, "Enter author name:");

        if (author == null || author.trim().isEmpty()) {
            return;
        }

        String category = JOptionPane.showInputDialog(this, "Enter category:");

        if (category == null || category.trim().isEmpty()) {
            return;
        }

        Book book = new Book(title, bookId, author, category);

        store.addBook(book);

        refreshInventory();

        JOptionPane.showMessageDialog(this, "Book added successfully");
    }
}
