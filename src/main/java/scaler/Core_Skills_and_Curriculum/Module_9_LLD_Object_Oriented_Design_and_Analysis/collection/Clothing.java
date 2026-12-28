package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.collection;

public class Clothing extends Item {
    private String size;

    public Clothing(int id, String name, double price, int quantity, String size) {
        super(id, name, price, quantity);
        this.size = size;
    }

    @Override
    public String toString() {
        return "Clothing{" + super.toString() + ", size='" + size + "'}";
    }
}
