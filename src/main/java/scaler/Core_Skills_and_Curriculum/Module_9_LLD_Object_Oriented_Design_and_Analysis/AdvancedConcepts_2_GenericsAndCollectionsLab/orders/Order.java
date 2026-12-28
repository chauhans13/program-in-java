package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.orders;

public class Order implements Comparable<Order>{

    private String id;
    private OrderType orderType;

    public Order(String id, OrderType orderType) {
        this.id = id;
        this.orderType = orderType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    @Override
    public int compareTo(Order o) {
         if(!this.orderType.equals(o.getOrderType())) {
             if(this.orderType == OrderType.EXPRESS){
                 return -1;
             }
             return 1;
         }
        return 0;
    }
}
