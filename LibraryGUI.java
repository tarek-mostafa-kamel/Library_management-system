import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class LibraryGUI extends JFrame {

    private final LibraryDataStore_singelton store;
    private final DefaultTableModel tableModel;
    private final JTable itemTable;
    private final JLabel summaryLabel;
    private final JButton availabilityButton;
    private ArrayList<LibraryItem> displayedItems;

    public LibraryGUI() {
        super("Library Management");
        store = LibraryDataStore_singelton.getInstance();
        displayedItems = new ArrayList<LibraryItem>();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(18, 18));

        JPanel content = new JPanel(new BorderLayout(12, 16));
        content.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        content.setBackground(new Color(246, 248, 251));
        setContentPane(content);

        JLabel titleLabel = new JLabel("Library Management");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel subtitleLabel = new JLabel("Manage your books and keep track of availability.");
        subtitleLabel.setForeground(new Color(98, 108, 120));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.setOpaque(false);
        heading.add(titleLabel);
        heading.add(subtitleLabel);
        content.add(heading, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new Object[] { "Type", "Title", "Book ID", "Author", "Category", "Copy ID", "Status" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        itemTable = new JTable(tableModel);
        itemTable.setRowHeight(30);
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        itemTable.getTableHeader().setReorderingAllowed(false);
        itemTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent event) {
                if (!event.getValueIsAdjusting()) {
                    updateAvailabilityButton();
                }
            }
        });

        JScrollPane tableScrollPane = new JScrollPane(itemTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 227, 234)));
        content.add(tableScrollPane, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        summaryLabel = new JLabel();
        summaryLabel.setForeground(new Color(80, 90, 104));
        footer.add(summaryLabel, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton addBookButton = new JButton("Add book");
        availabilityButton = new JButton("Borrow");
        addBookButton.addActionListener(event -> showAddBookDialog());
        availabilityButton.addActionListener(event -> toggleAvailability());
        actions.add(availabilityButton);
        actions.add(addBookButton);
        footer.add(actions, BorderLayout.EAST);
        content.add(footer, BorderLayout.SOUTH);

        refreshInventory();
    }

    private void refreshInventory() {
        displayedItems = store.getItems();
        tableModel.setRowCount(0);

        int availableCount = 0;
        for (LibraryItem item : displayedItems) {
            String status = item.getIsAvailable() ? "Available" : "Borrowed";
            String bookId = "";
            String author = "";
            if (item instanceof Book) {
                Book book = (Book) item;
                bookId = String.valueOf(book.getBookId());
                author = book.getAuthor();
            }
            if (item.getIsAvailable()) {
                availableCount++;
            }
            tableModel.addRow(new Object[] {
                    item.getType(),
                    item.getTitle(),
                    bookId,
                    author,
                    item.getCategory(),
                    item.getCopyId(),
                    status
            });
        }

        summaryLabel.setText(displayedItems.size() + " items  |  " + availableCount + " available");
        updateAvailabilityButton();
    }

    private void updateAvailabilityButton() {
        int selectedRow = itemTable.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= displayedItems.size()) {
            availabilityButton.setEnabled(false);
            availabilityButton.setText("Borrow / return");
            return;
        }

        LibraryItem selectedItem = displayedItems.get(selectedRow);
        availabilityButton.setEnabled(true);
        availabilityButton.setText(selectedItem.getIsAvailable() ? "Borrow" : "Return");
    }

    private void toggleAvailability() {
        int selectedRow = itemTable.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= displayedItems.size()) {
            return;
        }

        LibraryItem selectedItem = displayedItems.get(selectedRow);
        selectedItem.setAvailable(!selectedItem.getIsAvailable());
        refreshInventory();
        itemTable.setRowSelectionInterval(selectedRow, selectedRow);
    }

    private void showAddBookDialog() {
        JTextField titleField = new JTextField(20);
        JTextField authorField = new JTextField(20);
        JTextField categoryField = new JTextField("General", 20);
        JTextField bookIdField = new JTextField(20);

        JPanel fields = new JPanel(new GridLayout(0, 2, 8, 8));
        fields.add(new JLabel("Title"));
        fields.add(titleField);
        fields.add(new JLabel("Author"));
        fields.add(authorField);
        fields.add(new JLabel("Category"));
        fields.add(categoryField);
        fields.add(new JLabel("Book ID"));
        fields.add(bookIdField);

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add a book",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String category = categoryField.getText().trim();
        String bookIdText = bookIdField.getText().trim();
        if (title.isEmpty() || author.isEmpty() || category.isEmpty() || bookIdText.isEmpty()) {
            showInputError("Please fill in every field.");
            return;
        }

        try {
            int bookId = Integer.parseInt(bookIdText);
            store.addBook(new Book(title, bookId, author, category));
            refreshInventory();
        } catch (NumberFormatException exception) {
            showInputError("Book ID must be a whole number.");
        }
    }

    private void showInputError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid book details",
                JOptionPane.ERROR_MESSAGE);
    }
}
