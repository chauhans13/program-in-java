package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.AdvancedConcepts_2_GenericsAndCollectionsLab.model;

public class Electronics extends Item{

    private int warranty;

    public Electronics(int id, String name, double price, int quantity, int warranty) {
        super(String.valueOf(id), name, price, quantity);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }
}
