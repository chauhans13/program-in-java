package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.lamdaAndException;

import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection.Book;
import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection.Clothing;
import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection.Electronics;
import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream {
    public static void main(String[] args) {

        List<Item> itmeList = new ArrayList<>(Arrays.asList(new Item(1,"a",100,1),
                new Item(2,"b",50,1),
                new Item(3,"c",200,1),
                new Item(4,"d",300,1),
                new Item(5,"e",70,1),
                new Item(6,"f",0,0),
                new Item(7,"g",500,1)

    ));
        final List<Integer> itemIds = itmeList.stream().map(item -> item.getId()).collect(Collectors.toList());
        itmeList.stream().map(item -> item.getId()).forEach(System.out::println);
        itmeList.stream().map(item -> item.getName().toLowerCase()).forEach(System.out::println);

        itmeList.stream().filter(item -> item.getPrice()>100).forEach(System.out::println);

        itmeList.stream().filter(item -> item.getQuantity() == 0).forEach(item -> System.out.println(item.getName()));
        boolean anyZeroQuantity = itmeList.stream()
                .anyMatch(item -> item.getQuantity() == 0);

        if (anyZeroQuantity) {
            System.out.println("There is at least one item with quantity zero!");
        }


        List<Item> variousIteams = new ArrayList<>(Arrays.asList(new Electronics(1,"Laptop",100,10,2),
                new Clothing(2,"T-shirt",300,20,"4"),
                new Book(3,"Java",500,40,"Jame Gosling")));

        variousIteams.stream().filter(item -> item.getPrice()>1000 && item.getQuantity()>0).map(item -> item.getName()).distinct().sorted().limit(5).collect(Collectors.toList());

    /// Task 4
/// Calculate Total Quantity of All Items
        int totalQuantity = variousIteams.stream()
                .map(Item::getQuantity)
                .reduce(0, Integer::sum);

        System.out.println("Total Quantity: " + totalQuantity);

 //Find the Most Expensive Item
        Item mostExpensive = variousIteams.stream()
                .reduce((item1, item2) -> item1.getPrice() > item2.getPrice() ? item1 : item2)
                .orElse(null);  // In case list is empty

        if (mostExpensive != null) {
            System.out.println("Most Expensive Item: " + mostExpensive.getName() + " at " + mostExpensive.getPrice());
        }
   ///Concatenate All Item Names into a Comma-Separated String
        String allNames = variousIteams.stream()
                .map(Item::getName)
                .reduce((name1, name2) -> name1 + ", " + name2)
                .orElse("");

        System.out.println("All Item Names: " + allNames);

   ///////////////////// Task 5

        Inventory inventory = new Inventory();

        try {
            Item item1 = new Item(1, "Laptop", 75000.0, 5);
            Item item2 = new Item(2, "Mouse", 500.0, 10);
            Item item3 = new Item(1, "Keyboard", 1500.0, 8);  // Duplicate ID

            inventory.addItem(item1);
            inventory.addItem(item2);
            inventory.addItem(item3);  // Should throw DuplicateItemException

        } catch (DuplicateItemException e) {
            System.out.println("DuplicateItemException: " + e.getMessage());
        } catch (InvalidQuantityException e) {
            System.out.println("InvalidQuantityException: " + e.getMessage());
        }

        try {
            inventory.updateItem(2, -5);  // Should throw InvalidQuantityException
        } catch (InvalidQuantityException e) {
            System.out.println("InvalidQuantityException: " + e.getMessage());
        }

        inventory.printInventory();

        ///////////////// Task 6
        Inventory invt = new Inventory();

        try {
            Item item1 = new Item(1, "Laptop", 75000.0, 5);
            invt.addItem(item1);

            // Try to fetch an existing item
            Item foundItem = invt.getItem(1);
            System.out.println("Found Item: " + foundItem);

            // Try to fetch a non-existing item (should throw exception)
            Item notFoundItem = invt.getItem(99);

        } catch (DuplicateItemException e) {
            System.out.println("DuplicateItemException: " + e.getMessage());
        } catch (InvalidQuantityException e) {
            System.out.println("InvalidQuantityException: " + e.getMessage());
        } catch (ItemNotFoundException e) {
            System.out.println("ItemNotFoundException: " + e.getMessage());
        }

    }
}
