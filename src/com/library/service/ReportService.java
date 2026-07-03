package com.library.service;

import com.library.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportService {

    private final Connection connection;

    public ReportService() {

        connection = DatabaseConnection
                .getInstance()
                .getConnection();
    }

    public int getTotalBooks() {

        return getCount(
                "SELECT COUNT(*) FROM books"
        );
    }

    public int getTotalMembers() {

        return getCount(
                "SELECT COUNT(*) FROM members"
        );
    }

    public int getBorrowedBooks() {

        return getCount(
                """
                SELECT COUNT(*)
                FROM transactions
                WHERE status = 'BORROWED'
                """
        );
    }

    public int getOverdueBooks() {

        return getCount(
                """
                SELECT COUNT(*)
                FROM transactions
                WHERE status = 'BORROWED'
                AND due_date < CURRENT_DATE
                """
        );
    }

    private int getCount(String sql) {

        if (connection == null) {

            return 0;
        }

        try (
                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            if (resultSet.next()) {

                return resultSet.getInt(1);
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Report count error: "
                            + exception.getMessage()
            );
        }

        return 0;
    }

    public String generateOverdueReport() {

        StringBuilder report =
                new StringBuilder();

        report.append(
                "========================================\n"
        );

        report.append(
                "          OVERDUE BOOK REPORT\n"
        );

        report.append(
                "========================================\n\n"
        );

        String sql = """
                SELECT
                    t.id,
                    b.title,
                    m.name,
                    t.borrow_date,
                    t.due_date
                FROM transactions t
                JOIN books b
                    ON t.book_id = b.id
                JOIN members m
                    ON t.member_id = m.id
                WHERE t.status = 'BORROWED'
                AND t.due_date < CURRENT_DATE
                ORDER BY t.due_date
                """;

        int count = 0;

        if (connection == null) {

            report.append(
                    "Database connection unavailable."
            );

            return report.toString();
        }

        try (
                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                count++;

                report.append(
                        "Transaction ID : "
                );

                report.append(
                        resultSet.getInt("id")
                );

                report.append("\n");

                report.append(
                        "Book           : "
                );

                report.append(
                        resultSet.getString("title")
                );

                report.append("\n");

                report.append(
                        "Member         : "
                );

                report.append(
                        resultSet.getString("name")
                );

                report.append("\n");

                report.append(
                        "Borrow Date    : "
                );

                report.append(
                        resultSet.getDate("borrow_date")
                );

                report.append("\n");

                report.append(
                        "Due Date       : "
                );

                report.append(
                        resultSet.getDate("due_date")
                );

                report.append("\n");

                report.append(
                        "----------------------------------------\n"
                );
            }

        } catch (SQLException exception) {

            report.append(
                    "Unable to generate overdue report: "
            );

            report.append(
                    exception.getMessage()
            );
        }

        if (count == 0) {

            report.append(
                    "No overdue books found.\n"
            );
        }

        report.append(
                "\nTotal Overdue Books: "
        );

        report.append(count);

        return report.toString();
    }

    public String generateAvailabilityReport() {

        StringBuilder report =
                new StringBuilder();

        report.append(
                "========================================\n"
        );

        report.append(
                "       BOOK AVAILABILITY REPORT\n"
        );

        report.append(
                "========================================\n\n"
        );

        String sql = """
                SELECT
                    isbn,
                    title,
                    author,
                    quantity,
                    available
                FROM books
                ORDER BY title
                """;

        if (connection == null) {

            report.append(
                    "Database connection unavailable."
            );

            return report.toString();
        }

        try (
                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                report.append(
                        "ISBN      : "
                );

                report.append(
                        resultSet.getString("isbn")
                );

                report.append("\n");

                report.append(
                        "Title     : "
                );

                report.append(
                        resultSet.getString("title")
                );

                report.append("\n");

                report.append(
                        "Author    : "
                );

                report.append(
                        resultSet.getString("author")
                );

                report.append("\n");

                report.append(
                        "Quantity  : "
                );

                report.append(
                        resultSet.getInt("quantity")
                );

                report.append("\n");

                report.append(
                        "Available : "
                );

                report.append(
                        resultSet.getInt("available")
                );

                report.append("\n");

                report.append(
                        "Borrowed  : "
                );

                int quantity =
                        resultSet.getInt("quantity");

                int available =
                        resultSet.getInt("available");

                report.append(
                        quantity - available
                );

                report.append("\n");

                report.append(
                        "----------------------------------------\n"
                );
            }

        } catch (SQLException exception) {

            report.append(
                    "Unable to generate availability report: "
            );

            report.append(
                    exception.getMessage()
            );
        }

        return report.toString();
    }
}