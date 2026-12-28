package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeUser;

import java.util.HashMap;
import java.util.Map;

public class UserPrototypeRegistryImpl implements UserPrototypeRegistry {
    private final Map<UserType,User> userPrototypes = new HashMap<>();
    @Override
    public void addPrototype(String string, User user) {
       userPrototypes.put(user.getType(),user);
    }

    @Override
    public User getPrototype(UserType type) {
        return userPrototypes.get(type);
    }

    @Override
    public User clone(UserType type) {
        User prototype = userPrototypes.get(type);
        if(prototype == null){
            throw new IllegalArgumentException("No prototype registered for type:" + type);
        }
        return prototype.cloneObject();
    }
}
