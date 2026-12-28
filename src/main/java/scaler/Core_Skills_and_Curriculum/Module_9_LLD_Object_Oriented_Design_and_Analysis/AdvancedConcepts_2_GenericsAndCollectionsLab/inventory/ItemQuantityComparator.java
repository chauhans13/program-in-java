package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.inventory;

import scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.model.Item;

import java.util.Comparator;

public class ItemQuantityComparator implements Comparator<Item> {

    @Override
    public int compare(Item o1, Item o2) {
        if(o1.getQuantity()<o2.getQuantity()){
            return -1;
        }

        if(o1.getQuantity()>o2.getQuantity()){
            return 1;
        }
        return 0;
    }
}
