package ru.mirea.task27;

import java.util.ArrayList;

public class hashtab {
    private static class Entry {
        String key, value;
        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<ArrayList<Entry>> table = new ArrayList<>();

    public hashtab() { hashtabInit(); }

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), 17);
    }

    public void hashtabInit() {
        table.clear();
        for (int i = 0; i < 17; i++) table.add(new ArrayList<>());
    }

    public void hashtabAdd(String key, String value) {
        for (Entry e : table.get(hashtabHash(key))) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }
        table.get(hashtabHash(key)).add(new Entry(key, value));
    }

    public String hashtabLookup(String key) {
        for (Entry e : table.get(hashtabHash(key)))
            if (e.key.equals(key)) return e.value;
        return null;
    }

    public void hashtabDelete(String key) {
        table.get(hashtabHash(key)).removeIf(e -> e.key.equals(key));
    }
}
