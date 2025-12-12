import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        Library library = context.getBean(Library.class);

        for (Shelf shelf : library.getShelves()) {
            for (Book book : shelf.getBooks()) {
                System.out.println(book.getTitle() + " by " + book.getAuthor() +
                        ", borrowed by: " + book.getUser().getName() + " " + book.getUser().getSurname());
            }
        }
    }
}
