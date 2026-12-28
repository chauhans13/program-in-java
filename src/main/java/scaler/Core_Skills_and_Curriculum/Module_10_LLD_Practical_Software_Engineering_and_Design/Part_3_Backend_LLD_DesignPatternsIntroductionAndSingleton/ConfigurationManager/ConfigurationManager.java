package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.ConfigurationManager;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

// Abstract base class
abstract class FileBasedConfigurationManager_1 {
    protected Properties properties = new Properties();
    private String configFilePath;

    public FileBasedConfigurationManager_1(String configFilePath) {
        this.configFilePath = configFilePath;
        load();
    }

    protected void load() {
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void save() {
        try (FileOutputStream fos = new FileOutputStream(configFilePath)) {
            properties.store(fos, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public abstract String getConfiguration(String key);
    public abstract <T> T getConfiguration(String key, Class<T> type);
    public abstract void setConfiguration(String key, String value);
    public abstract <T> void setConfiguration(String key, T value);
    public abstract void removeConfiguration(String key);
    public abstract void clear();
}

// Singleton configuration manager
public class ConfigurationManager extends FileBasedConfigurationManager {
    private static ConfigurationManager instance;
    private static final String DEFAULT_CONFIG_FILE = "app.properties";

    private ConfigurationManager() {
        //super(DEFAULT_CONFIG_FILE);
    }

    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public static synchronized void resetInstance() {
        instance = null;
    }

    @Override
    public String getConfiguration(String key) {
        return properties.getProperty(key);
    }

    @Override
    public <T> T getConfiguration(String key, Class<T> type) {
        String value = properties.getProperty(key);
        if (value == null) return null;
        try {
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
      //  save();
    }

    @Override
    public <T> void setConfiguration(String key, T value) {
        properties.setProperty(key, value.toString());
        //save();
    }

    @Override
    public void removeConfiguration(String key) {
        properties.remove(key);
        //save();
    }

    @Override
    public void clear() {
        properties.clear();
       // save();
    }
}
