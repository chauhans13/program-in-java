package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeUser;

public interface UserPrototypeRegistry {

    void addPrototype(String string, User user);

    User getPrototype(UserType type);

    User clone(UserType type);
}