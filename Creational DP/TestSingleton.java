class ConfigManager {

    private static ConfigManager instance;

    private ConfigManager() {}

    public static ConfigManager getInstance() {
        if(instance == null){
            instance = new ConfigManager();
        }
        return instance;
    }

    public void showConfig() {
        System.out.println("Application Configuration Loaded");
    }
}

public class TestSingleton
 {
    public static void main(String[] args) {
        ConfigManager c1 = ConfigManager.getInstance();
        c1.showConfig();
    }
}