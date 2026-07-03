package com.library.gui;

import com.library.dao.BookDAO;
import com.library.model.Book;
import com.library.util.ValidationUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookPanel extends JPanel {

    private final BookDAO bookDAO;

    private final DefaultTableModel tableModel;
    private final JTable bookTable;

    private final JTextField isbnField;
    private final JTextField titleField;
    private final JTextField authorField;
    private final JTextField genreField;
    private final JTextField yearField;
    private final JTextField quantityField;
    private final JTextField searchField;

    public BookPanel() {

        bookDAO = new BookDAO();

        setLayout(new BorderLayout());

        JLabel heading =
                new JLabel(
                        "Book Management",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        add(heading, BorderLayout.NORTH);

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                3,
                                4,
                                10,
                                10
                        )
                );

        isbnField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        genreField = new JTextField();
        yearField = new JTextField();
        quantityField = new JTextField();

        formPanel.add(new JLabel("ISBN"));
        formPanel.add(isbnField);

        formPanel.add(new JLabel("Title"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Author"));
        formPanel.add(authorField);

        formPanel.add(new JLabel("Genre"));
        formPanel.add(genreField);

        formPanel.add(new JLabel("Year"));
        formPanel.add(yearField);

        formPanel.add(new JLabel("Quantity"));
        formPanel.add(quantityField);

        String[] columns = {
                "ID",
                "ISBN",
                "Title",
                "Author",
                "Genre",
                "Year",
                "Quantity",
                "Available"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        bookTable =
                new JTable(tableModel);

        bookTable.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        bookTable
                .getSelectionModel()
                .addListSelectionListener(
                        event -> {

                            if (!event.getValueIsAdjusting()) {

                                loadSelectedBook();
                            }
                        }
                );

        JPanel topPanel =
                new JPanel(
                        new BorderLayout()
                );

        topPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        JPanel buttonPanel =
                new JPanel();

        JButton addButton =
                new JButton("Add");

        JButton updateButton =
                new JButton("Update");

        JButton deleteButton =
                new JButton("Delete");

        JButton clearButton =
                new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        topPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(
                topPanel,
                BorderLayout.WEST
        );

        add(
                new JScrollPane(bookTable),
                BorderLayout.CENTER
        );

        JPanel searchPanel =
                new JPanel();

        searchField =
                new JTextField(30);

        JButton searchButton =
                new JButton("Search");

        JButton refreshButton =
                new JButton("Refresh");

        searchPanel.add(
                new JLabel(
                        "Search:"
                )
        );

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        add(
                searchPanel,
                BorderLayout.SOUTH
        );

        addButton.addActionListener(
                event -> addBook()
        );

        updateButton.addActionListener(
                event -> updateBook()
        );

        deleteButton.addActionListener(
                event -> deleteBook()
        );

        clearButton.addActionListener(
                event -> clearFields()
        );

        searchButton.addActionListener(
                event -> searchBooks()
        );

        refreshButton.addActionListener(
                event -> loadBooks()
        );

        loadBooks();
    }

    private void addBook() {

        try {

            Book book = createBook();

            if (book == null) {
                return;
            }

            if (bookDAO.addBook(book)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book added successfully!"
                );

                clearFields();
                loadBooks();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to add book."
                );
            }

        } catch (NumberFormatException exception) {

            JOptionPane.showMessageDialog(
                    this,
                    "Year and quantity must be numbers."
            );
        }
    }

    private void updateBook() {

        int row =
                bookTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a book first."
            );

            return;
        }

        try {

            Book book = createBook();

            if (book == null) {
                return;
            }

            book.setId(
                    (Integer)
                            tableModel.getValueAt(
                                    row,
                                    0
                            )
            );

            book.setAvailable(
                    (Integer)
                            tableModel.getValueAt(
                                    row,
                                    7
                            )
            );

            if (bookDAO.updateBook(book)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book updated successfully!"
                );

                clearFields();
                loadBooks();
            }

        } catch (NumberFormatException exception) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid numeric value."
            );
        }
    }

    private void deleteBook() {

        int row =
                bookTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a book first."
            );

            return;
        }

        int id =
                (Integer)
                        tableModel.getValueAt(
                                row,
                                0
                        );

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete selected book?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm
                == JOptionPane.YES_OPTION) {

            if (bookDAO.deleteBook(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book deleted successfully!"
                );

                clearFields();
                loadBooks();
            }
        }
    }

    private Book createBook() {

        String isbn =
                isbnField.getText().trim();

        String title =
                titleField.getText().trim();

        String author =
                authorField.getText().trim();

        String genre =
                genreField.getText().trim();

        int year =
                Integer.parseInt(
                        yearField.getText().trim()
                );

        int quantity =
                Integer.parseInt(
                        quantityField.getText().trim()
                );

        if (!ValidationUtils.isValidISBN(isbn)
                || !ValidationUtils.isNotEmpty(title)
                || !ValidationUtils.isNotEmpty(author)
                || !ValidationUtils.isValidYear(year)
                || !ValidationUtils
                .isValidQuantity(quantity)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid book information."
            );

            return null;
        }

        return new Book(
                isbn,
                title,
                author,
                genre,
                year,
                quantity
        );
    }

    private void loadBooks() {

        displayBooks(
                bookDAO.getAllBooks()
        );
    }

    private void searchBooks() {

        displayBooks(
                bookDAO.searchBooks(
                        searchField
                                .getText()
                                .trim()
                )
        );
    }

    private void displayBooks(
            List<Book> books) {

        tableModel.setRowCount(0);

        for (Book book : books) {

            tableModel.addRow(
                    new Object[]{
                            book.getId(),
                            book.getIsbn(),
                            book.getTitle(),
                            book.getAuthor(),
                            book.getGenre(),
                            book.getYear(),
                            book.getQuantity(),
                            book.getAvailable()
                    }
            );
        }
    }

    private void loadSelectedBook() {

        int row =
                bookTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        isbnField.setText(
                tableModel.getValueAt(
                        row,
                        1
                ).toString()
        );

        titleField.setText(
                tableModel.getValueAt(
                        row,
                        2
                ).toString()
        );

        authorField.setText(
                tableModel.getValueAt(
                        row,
                        3
                ).toString()
        );

        genreField.setText(
                tableModel.getValueAt(
                        row,
                        4
                ).toString()
        );

        yearField.setText(
                tableModel.getValueAt(
                        row,
                        5
                ).toString()
        );

        quantityField.setText(
                tableModel.getValueAt(
                        row,
                        6
                ).toString()
        );
    }

    private void clearFields() {

        isbnField.setText("");
        titleField.setText("");
        authorField.setText("");
        genreField.setText("");
        yearField.setText("");
        quantityField.setText("");

        bookTable.clearSelection();
    }
}