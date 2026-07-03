import com.library.dao.BookDAO;
import com.library.model.Book;

import java.util.List;

public class BookDAOTest {

    public static void main(String[] args) {

        BookDAO bookDAO = new BookDAO();

        System.out.println("=== BOOK DAO TEST ===");

        Book book = new Book(
                "9789355423482",
                "Java Programming",
                "Om Mishra",
                "Programming",
                2026,
                5
        );

        boolean added = bookDAO.addBook(book);

        System.out.println(
                "Add Book Test: "
                        + (added ? "PASSED" : "FAILED")
        );

        List<Book> books =
                bookDAO.searchBooks("Java");

        System.out.println(
                "Search Book Test: "
                        + (!books.isEmpty()
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "Books Found: "
                        + books.size()
        );

        for (Book foundBook : books) {

            System.out.println(
                    foundBook.getTitle()
                            + " - "
                            + foundBook.getAuthor()
            );
        }

        System.out.println(
                "=== TEST COMPLETED ==="
        );
    }
}