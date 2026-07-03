package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.MemberDAO;
import com.library.dao.TransactionDAO;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;

import java.time.LocalDate;

public class LibraryService {

    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final TransactionDAO transactionDAO;

    public LibraryService() {

        bookDAO = new BookDAO();
        memberDAO = new MemberDAO();
        transactionDAO = new TransactionDAO();
    }

    public String borrowBook(
            int bookId,
            int memberId) {

        Book book =
                bookDAO.getBookById(bookId);

        Member member =
                memberDAO.getMemberById(memberId);

        if (book == null) {

            return "Book not found.";
        }

        if (member == null) {

            return "Member not found.";
        }

        if (!"Active".equalsIgnoreCase(
                member.getStatus())) {

            return "Member account is inactive.";
        }

        if (book.getAvailable() <= 0) {

            return "Book is currently unavailable.";
        }

        if (transactionDAO.hasActiveBorrow(
                bookId,
                memberId)) {

            return "Member has already borrowed this book.";
        }

        LocalDate borrowDate =
                LocalDate.now();

        LocalDate dueDate =
                borrowDate.plusDays(14);

        Transaction transaction =
                new Transaction(
                        bookId,
                        memberId,
                        borrowDate,
                        dueDate,
                        "BORROWED"
                );

        boolean transactionCreated =
                transactionDAO.addTransaction(
                        transaction
                );

        if (!transactionCreated) {

            return "Unable to create borrow transaction.";
        }

        boolean availabilityUpdated =
                bookDAO.updateAvailability(
                        bookId,
                        book.getAvailable() - 1
                );

        if (!availabilityUpdated) {

            return "Book borrowed, but availability update failed.";
        }

        return "Book borrowed successfully!\n"
                + "Borrow Date: "
                + borrowDate
                + "\nDue Date: "
                + dueDate;
    }

    public String returnBook(
            int transactionId) {

        Transaction transaction =
                transactionDAO
                        .getTransactionById(
                                transactionId
                        );

        if (transaction == null) {

            return "Transaction not found.";
        }

        if ("RETURNED".equalsIgnoreCase(
                transaction.getStatus())) {

            return "Book has already been returned.";
        }

        Book book =
                bookDAO.getBookById(
                        transaction.getBookId()
                );

        if (book == null) {

            return "Book information not found.";
        }

        boolean returned =
                transactionDAO.returnTransaction(
                        transactionId
                );

        if (!returned) {

            return "Unable to return book.";
        }

        boolean availabilityUpdated =
                bookDAO.updateAvailability(
                        book.getId(),
                        book.getAvailable() + 1
                );

        if (!availabilityUpdated) {

            return "Book returned, but availability update failed.";
        }

        LocalDate returnDate =
                LocalDate.now();

        String message =
                "Book returned successfully!\n"
                        + "Return Date: "
                        + returnDate;

        if (returnDate.isAfter(
                transaction.getDueDate())) {

            long overdueDays =
                    java.time.temporal.ChronoUnit
                            .DAYS
                            .between(
                                    transaction.getDueDate(),
                                    returnDate
                            );

            message +=
                    "\nOverdue Days: "
                            + overdueDays;
        }

        return message;
    }
}