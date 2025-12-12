import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class Config {

    @Bean
    public User thomas() {
        return new User(502, "Thomas", "Smith");
    }

    @Bean
    public User availableBookUser() {
        return new User(0, "Available", "Book");
    }

    @Bean
    public Book book1(@Qualifier("thomas") User user) {
        return new Book("Book 1", "Author A", user);
    }

    @Bean
    public Book book2(@Qualifier("thomas") User user) {
        return new Book("Book 2", "Author B", user);
    }

    @Bean
    public Book book3(@Qualifier("availableBookUser") User user) {
        return new Book("Book 3", "Author C", user);
    }

    @Bean
    public Book book4(@Qualifier("availableBookUser") User user) {
        return new Book("Book 4", "Author D", user);
    }

    @Bean
    public Book book5(@Qualifier("availableBookUser") User user) {
        return new Book("Book 5", "Author E", user);
    }

    @Bean
    public Book book6(@Qualifier("availableBookUser") User user) {
        return new Book("Book 6", "Author F", user);
    }

    @Bean
    public Shelf shelf1(Book book1, Book book2, Book book3) {
        return new Shelf(List.of(book1, book2, book3));
    }

    @Bean
    public Shelf shelf2(Book book4, Book book5, Book book6) {
        return new Shelf(List.of(book4, book5, book6));
    }

    @Bean
    public Library library(Shelf shelf1, Shelf shelf2) {
        return new Library(List.of(shelf1, shelf2));
    }
}
