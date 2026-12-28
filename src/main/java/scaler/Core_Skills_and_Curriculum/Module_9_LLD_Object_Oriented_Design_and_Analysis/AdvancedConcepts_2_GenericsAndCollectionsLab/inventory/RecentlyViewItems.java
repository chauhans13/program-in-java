package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.inventory;

import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.model.Item;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class RecentlyViewItems {
    private List<Item> items;
    private int MAX_SIZE = 3;

    public RecentlyViewItems() {
        items = new LinkedList<>();
    }

    public void addItem(Item item) {
        items.remove(item);
        // Remove the item if it already exists

       // items.addFirst(item);
        if(items.size() > MAX_SIZE) {
            //items.removeLast();
        }
    }

    public List<Item> getItems() {
        return new ArrayList<>(items);
    }
}