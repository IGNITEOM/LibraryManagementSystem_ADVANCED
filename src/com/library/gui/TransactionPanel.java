package com.library.gui;

import com.library.dao.BookDAO;
import com.library.dao.MemberDAO;
import com.library.dao.TransactionDAO;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import com.library.service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TransactionPanel extends JPanel {

    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final TransactionDAO transactionDAO;
    private final LibraryService libraryService;

    private final JComboBox<Book> bookBox;
    private final JComboBox<Member> memberBox;

    private final JTable transactionTable;
    private final DefaultTableModel tableModel;

    public TransactionPanel() {

        bookDAO = new BookDAO();
        memberDAO = new MemberDAO();
        transactionDAO = new TransactionDAO();
        libraryService = new LibraryService();

        setLayout(new BorderLayout());

        JLabel heading =
                new JLabel(
                        "Borrow and Return Management",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        add(
                heading,
                BorderLayout.NORTH
        );

        JPanel actionPanel =
                new JPanel();

        bookBox =
                new JComboBox<>();

        memberBox =
                new JComboBox<>();

        JButton borrowButton =
                new JButton("Borrow Book");

        JButton returnButton =
                new JButton("Return Selected");

        JButton refreshButton =
                new JButton("Refresh");

        actionPanel.add(
                new JLabel("Book:")
        );

        actionPanel.add(bookBox);

        actionPanel.add(
                new JLabel("Member:")
        );

        actionPanel.add(memberBox);

        actionPanel.add(borrowButton);
        actionPanel.add(returnButton);
        actionPanel.add(refreshButton);

        add(
                actionPanel,
                BorderLayout.SOUTH
        );

        String[] columns = {
                "ID",
                "Book ID",
                "Member ID",
                "Borrow Date",
                "Due Date",
                "Return Date",
                "Status"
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

        transactionTable =
                new JTable(tableModel);

        add(
                new JScrollPane(
                        transactionTable
                ),
                BorderLayout.CENTER
        );

        borrowButton.addActionListener(
                event -> borrowBook()
        );

        returnButton.addActionListener(
                event -> returnBook()
        );

        refreshButton.addActionListener(
                event -> refreshData()
        );

        refreshData();
    }

    private void borrowBook() {

        Book book =
                (Book)
                        bookBox.getSelectedItem();

        Member member =
                (Member)
                        memberBox.getSelectedItem();

        if (book == null
                || member == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select book and member."
            );

            return;
        }

        String message =
                libraryService.borrowBook(
                        book.getId(),
                        member.getId()
                );

        JOptionPane.showMessageDialog(
                this,
                message
        );

        refreshData();
    }

    private void returnBook() {

        int row =
                transactionTable
                        .getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a transaction first."
            );

            return;
        }

        int transactionId =
                (Integer)
                        tableModel.getValueAt(
                                row,
                                0
                        );

        String message =
                libraryService.returnBook(
                        transactionId
                );

        JOptionPane.showMessageDialog(
                this,
                message
        );

        refreshData();
    }

    private void refreshData() {

        loadBooks();
        loadMembers();
        loadTransactions();
    }

    private void loadBooks() {

        bookBox.removeAllItems();

        for (Book book :
                bookDAO.getAllBooks()) {

            if (book.getAvailable() > 0) {

                bookBox.addItem(book);
            }
        }
    }

    private void loadMembers() {

        memberBox.removeAllItems();

        for (Member member :
                memberDAO.getAllMembers()) {

            if ("Active".equalsIgnoreCase(
                    member.getStatus())) {

                memberBox.addItem(member);
            }
        }
    }

    private void loadTransactions() {

        List<Transaction> transactions =
                transactionDAO
                        .getAllTransactions();

        tableModel.setRowCount(0);

        for (Transaction transaction
                : transactions) {

            tableModel.addRow(
                    new Object[]{
                            transaction.getId(),
                            transaction.getBookId(),
                            transaction.getMemberId(),
                            transaction.getBorrowDate(),
                            transaction.getDueDate(),
                            transaction.getReturnDate(),
                            transaction.getStatus()
                    }
            );
        }
    }
}