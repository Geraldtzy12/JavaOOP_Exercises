import java.util.*;

class Book {
    private String title;
    public Book(String title) { this.title = title; }
    public String getTitle() { return title; }
}

class Library {
    private List<Book> books = new ArrayList<>();
    public void addBook(Book b) { books.add(b); }
    public void removeBook(String title) {
        books.removeIf(b -> b.getTitle().equalsIgnoreCase(title));
    }
    public void printBooks() {
        for (Book b : books) System.out.println(b.getTitle());
    }
}

public class LibraryExample {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book("Hamlet"));
        lib.addBook(new Book("Macbeth"));
        lib.printBooks();
        lib.removeBook("Hamlet");
        lib.printBooks();
    }
}