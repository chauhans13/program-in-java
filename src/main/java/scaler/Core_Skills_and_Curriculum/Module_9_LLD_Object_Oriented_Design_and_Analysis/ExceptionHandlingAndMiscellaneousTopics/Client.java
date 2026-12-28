package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.ExceptionHandlingAndMiscellaneousTopics;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Client {
    public static void main(String[] args) {

       // List<Item> items = new ArrayList<>(List.of(new Item("a","Apple",20.0,10 ),new Item("a","Banana",20.0,10 ) ));
        System.out.println("rrrrrrrrrrr");
        //printItemsIds(items);
    }

    private static void printItemsIds(List<Item> items) {
        final Set<String> itemIds = items.stream().map(item -> item.getId()).collect(Collectors.toSet());
        System.out.println(itemIds);
    }
}
