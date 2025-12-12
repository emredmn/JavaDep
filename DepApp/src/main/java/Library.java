// Library.java
import java.util.List;

public class Library {
    private List<Shelf> shelves;

    public Library(List<Shelf> shelves) {
        this.shelves = shelves;
    }

    public List<Shelf> getShelves() { return shelves; }
}
