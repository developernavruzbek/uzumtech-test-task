package task3_library.entity;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        for (Book book1 : books) {
            if (book1.getTitle().equalsIgnoreCase(book.getTitle())
                    &&  book1.getAuthor().equalsIgnoreCase(book.getAuthor())) {
                System.out.println("Book already exists");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Integer id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

     public boolean deleteBookById(int id) {
        return books.removeIf(book -> book.getId() == id);
    }

    public boolean updateBook(int id, String newTitle, String newAuthor, String newGenre) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (newTitle != null && !newTitle.isBlank()) {
                    book.setTitle(newTitle);
                }
                if (newAuthor != null && !newAuthor.isBlank()) {
                    book.setAuthor(newAuthor);
                }
                if (newGenre != null && !newGenre.isBlank()) {
                    book.setGenre(newGenre);
                }
                return true;
            }
        }
        return false;
    }

}
