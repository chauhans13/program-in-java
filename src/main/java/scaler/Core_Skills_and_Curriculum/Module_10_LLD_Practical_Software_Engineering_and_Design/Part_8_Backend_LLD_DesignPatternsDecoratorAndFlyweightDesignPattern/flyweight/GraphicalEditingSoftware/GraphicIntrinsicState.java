package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.GraphicalEditingSoftware;

import lombok.Getter;

@IntrinsicState
@Getter
public class GraphicIntrinsicState {
    private Image image;
    private int width;
    private int height;
    private String color;
    private GraphicType type;
}