package java8.flatMap;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class Developer {
    private Integer id;
    private String name;
    private Set<String> book;

    public void addBook(String book) {
        if (this.book == null) {
            this.book = new HashSet<>();
        }
        this.book.add(book);
    }

}
