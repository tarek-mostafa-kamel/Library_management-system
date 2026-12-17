package library.model;

import java.util.HashMap;

public class ItemRegistry {

    private HashMap<String, LibraryItem> prototypes;

    public ItemRegistry() {
        prototypes = new HashMap<String, LibraryItem>();
    }

    public void register(String key, LibraryItem prototype) {
        prototypes.put(key, prototype);
    }

    public LibraryItem getItem(String key) {
        LibraryItem prototype = prototypes.get(key);

        if (prototype == null) {
            System.out.println("Unknown item key: " + key);
            return null;
        }

        return prototype.clone();
    }
}
