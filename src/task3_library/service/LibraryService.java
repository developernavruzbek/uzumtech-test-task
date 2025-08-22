package task3_library.service;

import task3_library.entity.Library;

import java.util.Scanner;

import task3_library.entity.Book;
import task3_library.entity.Library;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class LibraryService {
    static Scanner intScanner = new Scanner(System.in);
    static Scanner strScanner = new Scanner(System.in);
    static Library library = new Library();

    static AtomicInteger idGenerator = new AtomicInteger(1);

    public static void serviceMenu() {
        String menu = """
                \n===== Library App Menu =====
                 1. Add Book
                 2. Show All Books
                 3. Update Book
                 4. Delete Book
                 5. Get Book by ID
                 6. Exit
                """;

        while (true) {
            System.out.println(menu);
            System.out.print("Choose an option: ");
            int choice = intScanner.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> showAllBooks();
                case 3 -> updateBook();
                case 4 -> deleteBook();
                case 5 -> getBook();
                case 6 -> {
                    System.out.println("The program has ended");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Enter book title: ");
        String title = strScanner.nextLine();

        System.out.print("Enter author: ");
        String author = strScanner.nextLine();

        System.out.print("Enter genre: ");
        String genre = strScanner.nextLine();

        int id = idGenerator.getAndIncrement();

        Book book = new Book(id, title, author, genre);
        library.addBook(book);

    }

    private static void showAllBooks() {
        var books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            books.forEach(System.out::println);
        }
    }

    private static void updateBook() {
        System.out.println("Enter book id to update: ");
        int id = intScanner.nextInt();
        intScanner.nextLine();

        System.out.println("Enter new title (or press Enter to skip): ");
        String newTitle = strScanner.nextLine();
        if (newTitle.isBlank()) newTitle = null;

        System.out.println("Enter new author (or press Enter to skip): ");
        String newAuthor = strScanner.nextLine();
        if (newAuthor.isBlank()) newAuthor = null;

        System.out.println("Enter new genre (or press Enter to skip): ");
        String newGenre = strScanner.nextLine();
        if (newGenre.isBlank()) newGenre = null;

        boolean updated = library.updateBook(id, newTitle, newAuthor, newGenre);
        if (updated) {
            System.out.println("Book updated successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }


    private static void deleteBook() {
        System.out.print("Enter book id to delete: ");
        int id = intScanner.nextInt();

        boolean deleted = library.deleteBookById(id);
        if (deleted) {
            System.out.println("Book deleted successfully!");
        } else {
            System.out.println("Book with this id not found!");
        }
    }

    private static void getBook() {
        System.out.print("Enter book id: ");
        int id = intScanner.nextInt();

        Book book = library.getBookById(id);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }
}

