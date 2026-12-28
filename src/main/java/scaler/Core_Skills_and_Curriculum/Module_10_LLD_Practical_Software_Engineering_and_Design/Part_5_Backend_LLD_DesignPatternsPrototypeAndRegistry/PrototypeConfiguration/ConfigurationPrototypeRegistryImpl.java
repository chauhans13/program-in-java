package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeConfiguration;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationPrototypeRegistryImpl implements ConfigurationPrototypeRegistry{

    private final Map<ConfigurationType,Configuration> configurationPrototypes = new HashMap<>();
    @Override
    public void addPrototype(Configuration user) {
        configurationPrototypes.put(user.getType(),user);
    }

    @Override
    public Configuration getPrototype(ConfigurationType type) {
        return configurationPrototypes.get(type);
    }

    @Override
    public Configuration clone(ConfigurationType type) {
        Configuration prototype = configurationPrototypes.get(type);
        if(type == null)
            throw  new IllegalArgumentException("Configuration prototype is not found for "+ type.name());
        return prototype.cloneObject();
    }
}
