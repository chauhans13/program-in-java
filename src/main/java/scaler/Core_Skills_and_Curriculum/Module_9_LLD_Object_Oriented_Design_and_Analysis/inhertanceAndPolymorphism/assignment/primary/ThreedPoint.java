package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.inhertanceAndPolymorphism.assignment.primary;

public class ThreedPoint extends Point{
    private int z;
    @Override
    public void display(){

        System.out.println("["+super.x+", "+super.y+", "+this.z+"]");

    }
}
