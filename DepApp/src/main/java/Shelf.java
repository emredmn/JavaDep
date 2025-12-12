// Shelf.java
import java.util.List;

public class Shelf {
    private List<Book> books;

    public Shelf(List<Book> books) {
        this.books = books;
    }

    public List<Book> getBooks() { return books; }
}
