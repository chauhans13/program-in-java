package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_8_Backend_LLD_DesignPatternsDecoratorAndFlyweightDesignPattern.flyweight.ChessUserOptimization;

public interface FlyweightRegistry {

    void addFlyweight(UserIntrinsicState flyweight);

    UserIntrinsicState getFlyweight(String email);
}