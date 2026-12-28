package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.GraphicalEditingSoftware;

public interface FlyweightRegistry {

    void addFlyweight(GraphicIntrinsicState flyweight);

    GraphicIntrinsicState getFlyweight(GraphicType graphicType);
}