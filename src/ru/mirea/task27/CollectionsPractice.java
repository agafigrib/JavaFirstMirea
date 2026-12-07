package ru.mirea.task27;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

public class CollectionsPractice {
    public static <T extends Comparable<? super T>> TreeSet<T> toTreeSet(HashSet<T> source) {
        return new TreeSet<>(source);
    }

    public static HashMap<String, String> createMap() {
        return new HashMap<>(Map.of(
                "Иванов", "Иван", "Петров", "Пётр",
                "Сидоров", "Иван", "Смирнов", "Антон",
                "Козлов", "Пётр", "Попов", "Олег",
                "Волков", "Антон", "Морозов", "Егор",
                "Соколов", "Павел", "Лебедев", "Михаил"));
    }

    public static int getSameFirstNameCount(Map<String, String> people, String name) {
        int count = 0;
        for (String value : people.values()) {
            if (value.equals(name)) count++;
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> people, String surname) {
        return people.containsKey(surname) ? 1 : 0;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        Map<String, Integer> frequencies = new HashMap<>();
        for (String name : people.values()) frequencies.merge(name, 1, Integer::sum);
        int repeated = 0;
        for (int count : frequencies.values()) {
            if (count > 1) repeated += count;
        }
        return repeated;
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        // Каждая фамилия является ключом и встречается максимум один раз.
        return 0;
    }

    public static void main(String[] args) {
        TreeSet<Integer> sorted = toTreeSet(new HashSet<>(java.util.List.of(3, 1, 2)));
        Map<String, String> people = createMap();
        DoubleHashTable table = new DoubleHashTable(8);
        table.put(1.25, "A");
        table.put(-3.5, "B");

        if (sorted.first() != 1 || people.size() != 10
                || getSameFirstNameCount(people, "Иван") != 2
                || getSameFirstNameCount(people) != 6
                || getSameLastNameCount(people) != 0
                || !"A".equals(table.get(1.25))
                || !"B".equals(table.remove(-3.5)) || table.get(-3.5) != null) {
            throw new AssertionError("Проверка практики 27 не прошла");
        }
        // По условию обычный запуск ничего не выводит.
        if (args.length == 1 && args[0].equals("--demo")) {
            System.out.println("Демонстрация коллекций. Ввод с клавиатуры не нужен.");
            System.out.println("TreeSet после преобразования: " + sorted);
            System.out.println("Записей в словаре: " + people.size());
            System.out.println("Людей с именем Иван: " + getSameFirstNameCount(people, "Иван"));
            System.out.println("Людей с повторяющимися именами: " + getSameFirstNameCount(people));
            System.out.println("Людей с повторяющимися фамилиями: " + getSameLastNameCount(people));
            System.out.println("Значение в хеш-таблице по ключу 1.25: " + table.get(1.25));
        }
    }
}

final class DoubleHashTable {
    private static final class Entry {
        final double key;
        String value;
        Entry next;

        Entry(double key, String value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Entry[] buckets;

    DoubleHashTable(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Ёмкость должна быть положительной");
        buckets = new Entry[capacity];
    }

    private int index(double key) {
        return Math.floorMod(Double.hashCode(key), buckets.length);
    }

    private Entry find(double key) {
        for (Entry entry = buckets[index(key)]; entry != null; entry = entry.next) {
            if (Double.compare(entry.key, key) == 0) return entry;
        }
        return null;
    }

    public void put(double key, String value) {
        java.util.Objects.requireNonNull(value);
        Entry entry = find(key);
        if (entry != null) {
            entry.value = value;
        } else {
            int i = index(key);
            buckets[i] = new Entry(key, value, buckets[i]);
        }
    }

    public String get(double key) {
        Entry entry = find(key);
        return entry == null ? null : entry.value;
    }

    public String remove(double key) {
        int i = index(key);
        Entry previous = null;
        for (Entry entry = buckets[i]; entry != null; entry = entry.next) {
            if (Double.compare(entry.key, key) == 0) {
                if (previous == null) buckets[i] = entry.next;
                else previous.next = entry.next;
                return entry.value;
            }
            previous = entry;
        }
        return null;
    }
}
