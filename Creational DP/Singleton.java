class CacheManager {

    private static CacheManager instance;

    private CacheManager(){}

    public static CacheManager getInstance() {
        if(instance == null){
            instance = new CacheManager();
        }
        return instance;
    }

    public void loadCache() {
        System.out.println("Cache Loaded");
    }
}

public class Singleton {
    public static void main(String[] args) {
        CacheManager c = CacheManager.getInstance();
        c.loadCache();
    }
}