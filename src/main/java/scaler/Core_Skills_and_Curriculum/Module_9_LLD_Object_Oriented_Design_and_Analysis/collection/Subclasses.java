package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Subclasses {
    public static void main(String[] args) {
        List<Item> items = new ArrayList<>();

        items.add(new Electronics(101, "Laptop", 75000.0, 5, 24));
        items.add(new Clothing(102, "T-Shirt", 499.0, 20, "L"));
        items.add(new Book(103, "Java Programming", 999.0, 15, "James Gosling"));
        items.add(new Electronics(104, "Smartphone", 25000.0, 10, 12));
        items.add(new Clothing(105, "Jeans", 1200.0, 8, "M"));

        System.out.println("Before Sorting:");
        for (Item item : items) {
            System.out.println(item);
        }

        Collections.sort(items);

        System.out.println("\nAfter Sorting by Name:");
        for (Item item : items) {
            System.out.println(item);
        }

    }
}
