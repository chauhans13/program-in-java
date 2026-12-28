package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection;

public class Electronics extends Item{

    private int warrantyInMonths;


    public Electronics(int id, String name, double price, int quantity, int warrantyInMonths) {
        super(id, name, price, quantity);
        this.warrantyInMonths = warrantyInMonths;
    }

    @Override
    public String toString() {
        return "Electronics{" + super.toString() + ", warranty=" + warrantyInMonths + " months}";
    }

}
