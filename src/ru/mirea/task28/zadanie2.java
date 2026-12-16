package ru.mirea.task28;

import java.util.HashMap;
import java.util.Map;

public class zadanie2 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Иван");
        map.put("Сидоров", "Алексей");
        map.put("Смирнов", "Андрей");
        map.put("Кузнецов", "Андрей");
        map.put("Попов", "Олег");
        map.put("Волков", "Павел");
        map.put("Соколов", "Дмитрий");
        map.put("Орлов", "Максим");
        map.put("Морозов", "Антон");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String value : map.values())
            if (value.equals(name)) count++;
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> map, String surname) {
        // В HashMap фамилия является уникальным ключом.
        return map.containsKey(surname) ? 1 : 0;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();
        if (map.size() != 10 || getSameFirstNameCount(map, "Иван") != 2
                || getSameLastNameCount(map, "Иванов") != 1)
            throw new AssertionError();
    }
}
