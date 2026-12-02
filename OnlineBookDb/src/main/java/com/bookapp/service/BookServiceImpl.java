
package com.bookapp.service;

import java.util.List;

import com.bookapp.dao.BookDaoImpl;
import com.bookapp.dao.IBookDao;
import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;

public class BookServiceImpl implements IBookService {

    private IBookDao bookDao = new BookDaoImpl();

    @Override
    public void addBook(Book book) {
        bookDao.addBook(book);
    }

    @Override
    public void updateBook(int bookId, double price) {
        bookDao.updateBook(bookId, price);
    }

    @Override
    public void deleteById(int bookId) {
        bookDao.deleteById(bookId);
    }

    @Override
    public Book getById(int bookId) throws BookNotFoundException {
        return bookDao.findById(bookId);
    }

    @Override
    public List<Book> getAll() {
        return bookDao.findAll();
    }

    @Override
    public List<Book> getByAuthorContains(String author)
            throws BookNotFoundException {
        return bookDao.findByAuthorContains(author);
    }

    @Override
    public List<Book> getByCategory(String category)
            throws BookNotFoundException {
        return bookDao.findByCategory(category);
    }

    @Override
    public List<Book> getByPriceLessThan(double price)
            throws BookNotFoundException {
        return bookDao.findByPriceLessThan(price);
    }

    @Override
    public List<Book> getByAuthorContainsAndCategory(
            String author, String category)
            throws BookNotFoundException {

        return bookDao.findByAuthorContainsAndCategory(
                author, category
        );
    }
}
