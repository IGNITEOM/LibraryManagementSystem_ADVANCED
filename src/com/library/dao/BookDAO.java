package com.library.dao;

import com.library.model.Book;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private final Connection connection;

    public BookDAO() {
        connection = DatabaseConnection
                .getInstance()
                .getConnection();
    }

    public boolean addBook(Book book) {

        String sql = """
                INSERT INTO books
                (isbn, title, author, genre, year, quantity, available)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getGenre());
            statement.setInt(5, book.getYear());
            statement.setInt(6, book.getQuantity());
            statement.setInt(7, book.getQuantity());

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Add book error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT * FROM books ORDER BY title";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {
                books.add(createBook(resultSet));
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Load books error: "
                            + exception.getMessage()
            );
        }

        return books;
    }

    public List<Book> searchBooks(String keyword) {

        List<Book> books = new ArrayList<>();

        String sql = """
                SELECT *
                FROM books
                WHERE isbn LIKE ?
                OR title LIKE ?
                OR author LIKE ?
                OR genre LIKE ?
                ORDER BY title
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String search =
                    "%" + keyword + "%";

            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);
            statement.setString(4, search);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {
                    books.add(createBook(resultSet));
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Search book error: "
                            + exception.getMessage()
            );
        }

        return books;
    }

    public Book getBookById(int id) {

        String sql =
                "SELECT * FROM books WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return createBook(resultSet);
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Find book error: "
                            + exception.getMessage()
            );
        }

        return null;
    }

    public boolean updateBook(Book book) {

        String sql = """
                UPDATE books
                SET isbn = ?,
                    title = ?,
                    author = ?,
                    genre = ?,
                    year = ?,
                    quantity = ?,
                    available = ?
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getGenre());
            statement.setInt(5, book.getYear());
            statement.setInt(6, book.getQuantity());
            statement.setInt(7, book.getAvailable());
            statement.setInt(8, book.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Update book error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean deleteBook(int id) {

        String sql =
                "DELETE FROM books WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Delete book error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean updateAvailability(
            int bookId,
            int available) {

        String sql = """
                UPDATE books
                SET available = ?
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, available);
            statement.setInt(2, bookId);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Update availability error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    private Book createBook(ResultSet resultSet)
            throws SQLException {

        return new Book(
                resultSet.getInt("id"),
                resultSet.getString("isbn"),
                resultSet.getString("title"),
                resultSet.getString("author"),
                resultSet.getString("genre"),
                resultSet.getInt("year"),
                resultSet.getInt("quantity"),
                resultSet.getInt("available")
        );
    }
}