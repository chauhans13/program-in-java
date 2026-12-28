package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.GraphicalEditingSoftware;

import java.util.HashMap;
import java.util.Map;

public class FlyweightRegistryImpl implements FlyweightRegistry{

    private Map<GraphicType,GraphicIntrinsicState> registry = new HashMap<>();
    @Override
    public void addFlyweight(GraphicIntrinsicState flyweight) {
        registry.put(flyweight.getType(),flyweight);
    }

    @Override
    public GraphicIntrinsicState getFlyweight(GraphicType graphicType) {
        return registry.get(graphicType);
    }
}
