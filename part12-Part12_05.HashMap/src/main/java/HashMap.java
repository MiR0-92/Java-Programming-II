import java.util.ArrayList;

public class HashMap<K, V> {
    private ArrayList<Pair<K, V>> values;

    public HashMap() {
        this.values = new ArrayList<>();

    }

    public void put(K key, V value) {

        if (this.values.isEmpty()) {
            this.values.add(new Pair<K, V>(key, value));

        }

        int index = getIndexBasedOnKey(key);

        if (key.equals(this.values.get(index).getKey())) {
            this.values.get(index).setValue(value);
        }

    }

    public V get(K key) {
        int index = getIndexBasedOnKey(key);
        if (this.values.contains(key)) {
            return this.values.get(index).getValue();
        }
        return null;
    }

    private int getIndexBasedOnKey(K key) {
        for (int i = 0; i < this.values.size(); i++) {
            if (key.equals(this.values.get(i).getKey())) {
                return i;
            }
        }
        return 0;
    }

}
