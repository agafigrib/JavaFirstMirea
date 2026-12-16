package ru.mirea.task28;

import java.util.ArrayList;

public class zadanie3 {
    private static class Entry {
        double key;
        String value;
        Entry(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<ArrayList<Entry>> table = new ArrayList<>();

    public zadanie3() {
        for (int i = 0; i < 17; i++) table.add(new ArrayList<>());
    }

    private int hash(double key) {
        return Math.floorMod(Double.hashCode(key), table.size());
    }

    public void put(double key, String value) {
        for (Entry e : table.get(hash(key))) {
            if (Double.compare(e.key, key) == 0) {
                e.value = value;
                return;
            }
        }
        table.get(hash(key)).add(new Entry(key, value));
    }

    public String get(double key) {
        for (Entry e : table.get(hash(key)))
            if (Double.compare(e.key, key) == 0) return e.value;
        return null;
    }

    public static void main(String[] args) {
        zadanie3 table = new zadanie3();
        table.put(1.5, "Первый");
        table.put(2.7, "Второй");
        System.out.println(table.get(2.7));
    }
}
