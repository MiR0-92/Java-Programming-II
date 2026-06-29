import java.util.HashMap;
import java.util.ArrayList;

public class StorageFacility {
    private HashMap<String, ArrayList<String>> facility;

    public StorageFacility() {
        this.facility = new HashMap<>();
    }

    public void add(String unit, String item) {
        this.facility.putIfAbsent(unit, new ArrayList<>());
        this.facility.get(unit).add(item);
    }

    public ArrayList<String> contents(String storageUnit) {
        return this.facility.getOrDefault(storageUnit, new ArrayList<>());
    }

    public void remove(String storageUnit, String item) {
        if (this.facility.containsKey(storageUnit)) {
            ArrayList<String> items = this.facility.get(storageUnit);
            if (items.contains(item)) {
                items.remove(item);
            }
            if (items.isEmpty()) {
                this.facility.remove(storageUnit, items);
            }

        }
    }

    public ArrayList<String> storageUnits() {
        ArrayList<String> storageUnits = new ArrayList<>();
        for (String unit : this.facility.keySet()) {
            storageUnits.add(unit);
        }

        return storageUnits;
    }
}
