package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.GraphicalEditingSoftware;

import lombok.Getter;

@ExtrinsicState
@Getter
public class GraphicExtrinsicState {
    private int x;
    private int y;
    private GraphicIntrinsicState graphicIntrinsicState;
}