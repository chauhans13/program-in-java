package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection;

public class Book extends Item {
    private String author;

    public Book(int id, String name, double price, int quantity, String author) {
        super(id, name, price, quantity);
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" + super.toString() + ", author='" + author + "'}";
    }
}
