package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.inventory;

import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.model.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventory<T extends Item> {

    private HashMap<String, T> items;

    public void add(T item) throws InvalidQuantityException {
        if(item.getQuantity() < 0) {
            throw new InvalidQuantityException("Quantity cannot be negative " +  item.getId());
        }
        if(items.containsKey(item.getId())) {
            throw new DuplicateItemException("Item already exists");
        }
        items.put(item.getId(),item);
    }
    public void remove(String id){
        items.remove(id);
    }
    public T get(String id){
        return items.get(id);
    }

    private List<T> getAll(){
       return new ArrayList<>(items.values());
    }
}
