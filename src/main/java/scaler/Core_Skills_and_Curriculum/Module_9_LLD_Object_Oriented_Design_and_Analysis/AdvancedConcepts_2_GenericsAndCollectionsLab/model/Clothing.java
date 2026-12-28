package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.model;

public class Clothing extends Item{

    private int size;

    public Clothing(int id, String name, double price, int quantity, int size) {
        super(String.valueOf(id), name, price, quantity);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
