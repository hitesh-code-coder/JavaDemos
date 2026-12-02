
package com.bookapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.util.ConnectionUtil;

public class BookDaoImpl implements IBookDao {

    // Convert ResultSet row into Book object
    private Book mapBook(ResultSet rs) throws SQLException {

        Book book = new Book(
                rs.getString("title"),
                rs.getString("author"),
                rs.getDouble("price"),
                rs.getString("category")
        );

        book.setBookId(rs.getInt("bookId"));

        return book;
    }

    // 1. Add book
    @Override
    public void addBook(Book book) {

        String sql = "INSERT INTO book(title, author, price, category) VALUES (?, ?, ?, ?)";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setString(4, book.getCategory());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to add book", e);
        }
    }

    // 2. Update book price
    @Override
    public void updateBook(int bookId, double price) {

        String sql = "UPDATE book SET price = ? WHERE bookId = ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book price updated successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to update book", e);
        }
    }

    // 3. Delete book
    @Override
    public void deleteById(int bookId) {

        String sql = "DELETE FROM book WHERE bookId = ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to delete book", e);
        }
    }

    // 4. Find book by ID
    @Override
    public Book findById(int bookId) throws BookNotFoundException {

        String sql = "SELECT * FROM book WHERE bookId = ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapBook(rs);
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to find book", e);
        }

        throw new BookNotFoundException(
                "Book not found with ID: " + bookId
        );
    }

    // 5. Find all books
    @Override
    public List<Book> findAll() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                books.add(mapBook(rs));
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to retrieve books", e);
        }

        return books;
    }

    // 6. Find books by author
    @Override
    public List<Book> findByAuthorContains(String author)
            throws BookNotFoundException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book WHERE author LIKE ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + author + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    books.add(mapBook(rs));
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to search by author", e);
        }

        if (books.isEmpty()) {
            throw new BookNotFoundException(
                    "No books found for author: " + author
            );
        }

        return books;
    }

    // 7. Find books by category
    @Override
    public List<Book> findByCategory(String category)
            throws BookNotFoundException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book WHERE category = ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    books.add(mapBook(rs));
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to search by category", e);
        }

        if (books.isEmpty()) {
            throw new BookNotFoundException(
                    "No books found in category: " + category
            );
        }

        return books;
    }

    // 8. Find books below a given price
    @Override
    public List<Book> findByPriceLessThan(double price)
            throws BookNotFoundException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book WHERE price < ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    books.add(mapBook(rs));
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to search by price", e);
        }

        if (books.isEmpty()) {
            throw new BookNotFoundException(
                    "No books found below price: " + price
            );
        }

        return books;
    }

    // 9. Find books by author and category
    @Override
    public List<Book> findByAuthorContainsAndCategory(
            String author, String category)
            throws BookNotFoundException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book WHERE author LIKE ? AND category = ?";

        try (Connection con = ConnectionUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + author + "%");
            ps.setString(2, category);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    books.add(mapBook(rs));
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to search books", e);
        }

        if (books.isEmpty()) {
            throw new BookNotFoundException(
                    "No books found for the given author and category"
            );
        }

        return books;
    }
}
