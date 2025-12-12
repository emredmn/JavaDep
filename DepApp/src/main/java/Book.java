// Book.java
public class Book {
    private String title;
    private String author;
    private User user;

    public Book(String title, String author, User user) {
        this.title = title;
        this.author = author;
        this.user = user;
    }

    // getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public User getUser() { return user; }
}
