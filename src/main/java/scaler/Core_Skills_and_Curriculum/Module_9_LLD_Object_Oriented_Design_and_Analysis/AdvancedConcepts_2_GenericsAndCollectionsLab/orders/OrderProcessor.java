package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.orders;

import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class OrderProcessor {

    public Queue<Order> orders;

    OrderProcessor(){
        orders = new PriorityQueue<>();
    }
    public Order processOrder(){
        return orders.poll();
    }

    public void addOrder(Order order){
        orders.offer(order);
    }
}
