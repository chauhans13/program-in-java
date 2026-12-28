package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.ChessUserOptimization;

import java.util.HashMap;
import java.util.Map;

public class FlyweightRegistryImpl implements  FlyweightRegistry{
    private Map<String, UserIntrinsicState> registy = new HashMap<>();

    @Override
    public void addFlyweight(UserIntrinsicState flyweight) {
        registy.put(flyweight.getEmail(),flyweight);
    }

    @Override
    public UserIntrinsicState getFlyweight(String email) {
        return registy.get(email);
    }
}
