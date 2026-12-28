package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.ConfigurationManager;

public class FileBasedConfigurationManagerImpl extends FileBasedConfigurationManager{

    private static FileBasedConfigurationManagerImpl instance = null;
    private static final String  DEFAULT_CONFIG_FILE = "app.properties";

    private FileBasedConfigurationManagerImpl(){
        super();
    }
    public static FileBasedConfigurationManager getInstance() {
        if(instance == null){
            synchronized (FileBasedConfigurationManagerImpl.class){
                if(instance == null)
                    instance = new FileBasedConfigurationManagerImpl();
            }
        }
        return instance;
    }


   public static void resetInstance() {
        instance = null;
    }

    @Override
    public String getConfiguration(String key) {
        return properties.getProperty(key);
    }

    @Override
   public  <T> T getConfiguration(String key, Class<T> type) {
        String value = properties.getProperty(key);
        if(value == null) return null;
        try{
            if (type == Integer.class) return type.cast(Integer.parseInt(value));
            if (type == Double.class) return type.cast(Double.parseDouble(value));
            if (type == Boolean.class) return type.cast(Boolean.parseBoolean(value));
            if (type == String.class) return type.cast(value);
        } catch (Exception e) {
            throw new IllegalArgumentException("Unable to convert " + key + " to " + type.getSimpleName());
        }
        throw new IllegalArgumentException("Unsupported type: " + type.getSimpleName());
    }

    @Override
    public void setConfiguration(String key, String value) {
        properties.setProperty(key, value);

    }

    @Override
   public  <T> void setConfiguration(String key, T value) {
        properties.setProperty(key, value.toString());

    }

    @Override
   public void removeConfiguration(String key) {
        properties.remove(key);

    }

    @Override
    public void clear() {
        properties.clear();

    }



}
