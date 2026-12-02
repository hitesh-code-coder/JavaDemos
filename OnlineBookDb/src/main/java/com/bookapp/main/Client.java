
package com.bookapp.main;

import java.util.List;
import java.util.Scanner;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.service.BookServiceImpl;
import com.bookapp.service.IBookService;

public class Client {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IBookService bookService = new BookServiceImpl();

        int choice;

        do {
            System.out.println("\n========== ONLINE BOOK STORE ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Author");
            System.out.println("5. Search Book by Category");
            System.out.println("6. Search Books by Price");
            System.out.println("7. Search by Author and Category");
            System.out.println("8. Update Book Price");
            System.out.println("9. Delete Book");
            System.out.println("10. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter book title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter category: ");
                        String category = sc.nextLine();

                        Book book = new Book(
                                title, author, price, category
                        );

                        bookService.addBook(book);
                        break;

                    case 2:

                        List<Book> allBooks = bookService.getAll();

                        System.out.println("\n===== ALL BOOKS =====");
                        printBooks(allBooks);
                        break;

                    case 3:

                        System.out.print("Enter book ID: ");
                        int bookId = sc.nextInt();

                        Book foundBook = bookService.getById(bookId);

                        System.out.println("\n===== BOOK FOUND =====");
                        System.out.println(foundBook);
                        break;

                    case 4:

                        System.out.print("Enter author name: ");
                        String searchAuthor = sc.nextLine();

                        List<Book> authorBooks =
                                bookService.getByAuthorContains(searchAuthor);

                        printBooks(authorBooks);
                        break;

                    case 5:

                        System.out.print("Enter category: ");
                        String searchCategory = sc.nextLine();

                        List<Book> categoryBooks =
                                bookService.getByCategory(searchCategory);

                        printBooks(categoryBooks);
                        break;

                    case 6:

                        System.out.print("Enter maximum price: ");
                        double maxPrice = sc.nextDouble();

                        List<Book> priceBooks =
                                bookService.getByPriceLessThan(maxPrice);

                        printBooks(priceBooks);
                        break;

                    case 7:

                        System.out.print("Enter author name: ");
                        String authorName = sc.nextLine();

                        System.out.print("Enter category: ");
                        String categoryName = sc.nextLine();

                        List<Book> filteredBooks =
                                bookService.getByAuthorContainsAndCategory(
                                        authorName, categoryName
                                );

                        printBooks(filteredBooks);
                        break;

                    case 8:

                        System.out.print("Enter book ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter new price: ");
                        double newPrice = sc.nextDouble();

                        bookService.updateBook(updateId, newPrice);
                        break;

                    case 9:

                        System.out.print("Enter book ID to delete: ");
                        int deleteId = sc.nextInt();

                        bookService.deleteById(deleteId);
                        break;

                    case 10:

                        System.out.println(
                                "Thank you for using Online Book Store!"
                        );
                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (BookNotFoundException e) {

                System.out.println(e.getMessage());

            } catch (IllegalStateException e) {

                System.out.println("Application error: " + e.getMessage());

            }

        } while (choice != 10);

        sc.close();
    }

    // Display a list of books
    public static void printBooks(List<Book> books) {

        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {

            System.out.println("\n===== BOOK DETAILS =====");

            for (Book book : books) {
                System.out.println(book);
            }
        }
    }
}
