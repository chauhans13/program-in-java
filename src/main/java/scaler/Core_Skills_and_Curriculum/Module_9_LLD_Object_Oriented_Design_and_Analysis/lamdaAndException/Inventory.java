package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.lamdaAndException;

import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection.Item;

import java.util.*;

public class Inventory {
    private Map<Integer, Item> items = new HashMap<>();


    public void addItem(Item item) throws InvalidQuantityException {
        if (items.containsKey(item.getId())) {
            throw new DuplicateItemException("Item with ID " + item.getId() + " already exists!");
        }
        if (item.getQuantity() < 0) {
            throw new InvalidQuantityException("Quantity cannot be negative!");
        }
        items.put(item.getId(), item);
    }


    public void updateItem(int id, int newQuantity) throws InvalidQuantityException {
        if (!items.containsKey(id)) {
            throw new NoSuchElementException("Item with ID " + id + " does not exist.");
        }
        if (newQuantity < 0) {
            throw new InvalidQuantityException("Quantity cannot be negative!");
        }
        Item item = items.get(id);
        item.setQuantity(newQuantity);
    }


    public Item getItem(int id) throws ItemNotFoundException {
        if (!items.containsKey(id)) {
            throw new ItemNotFoundException("Item with ID " + id + " not found.");
        }
        return items.get(id);
    }

    public void printInventory() {
        for (Item item : items.values()) {
            System.out.println(item);
        }
    }
}
