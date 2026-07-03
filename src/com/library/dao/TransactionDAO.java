package com.library.dao;

import com.library.model.Transaction;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    private final Connection connection;

    public TransactionDAO() {

        connection = DatabaseConnection
                .getInstance()
                .getConnection();
    }

    public boolean addTransaction(
            Transaction transaction) {

        String sql = """
                INSERT INTO transactions
                (book_id, member_id, borrow_date,
                due_date, return_date, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    transaction.getBookId()
            );

            statement.setInt(
                    2,
                    transaction.getMemberId()
            );

            statement.setDate(
                    3,
                    Date.valueOf(
                            transaction.getBorrowDate()
                    )
            );

            statement.setDate(
                    4,
                    Date.valueOf(
                            transaction.getDueDate()
                    )
            );

            if (transaction.getReturnDate()
                    == null) {

                statement.setNull(
                        5,
                        Types.DATE
                );

            } else {

                statement.setDate(
                        5,
                        Date.valueOf(
                                transaction.getReturnDate()
                        )
                );
            }

            statement.setString(
                    6,
                    transaction.getStatus()
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Add transaction error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public List<Transaction>
    getAllTransactions() {

        List<Transaction> transactions =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM transactions
                ORDER BY id DESC
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                transactions.add(
                        createTransaction(
                                resultSet
                        )
                );
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Load transaction error: "
                            + exception.getMessage()
            );
        }

        return transactions;
    }

    public Transaction getTransactionById(
            int id) {

        String sql = """
                SELECT *
                FROM transactions
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return createTransaction(
                            resultSet
                    );
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Find transaction error: "
                            + exception.getMessage()
            );
        }

        return null;
    }

    public boolean returnTransaction(
            int transactionId) {

        String sql = """
                UPDATE transactions
                SET return_date = CURRENT_DATE,
                    status = 'RETURNED'
                WHERE id = ?
                AND status = 'BORROWED'
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    transactionId
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Return transaction error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean hasActiveBorrow(
            int bookId,
            int memberId) {

        String sql = """
                SELECT COUNT(*)
                FROM transactions
                WHERE book_id = ?
                AND member_id = ?
                AND status = 'BORROWED'
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);
            statement.setInt(2, memberId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return resultSet
                            .getInt(1) > 0;
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Active borrow error: "
                            + exception.getMessage()
            );
        }

        return false;
    }

    private Transaction createTransaction(
            ResultSet resultSet)
            throws SQLException {

        Date returnDate =
                resultSet.getDate(
                        "return_date"
                );

        return new Transaction(
                resultSet.getInt("id"),
                resultSet.getInt("book_id"),
                resultSet.getInt("member_id"),
                resultSet
                        .getDate("borrow_date")
                        .toLocalDate(),
                resultSet
                        .getDate("due_date")
                        .toLocalDate(),
                returnDate == null
                        ? null
                        : returnDate.toLocalDate(),
                resultSet.getString("status")
        );
    }
}