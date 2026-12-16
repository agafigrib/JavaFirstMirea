package ru.mirea.task27;

public class Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        for (int i = 1; i <= 10; i++)
            table.hashtabAdd("key" + i, "value" + i);
        for (int i = 1; i <= 10; i++)
            System.out.println("key" + i + ": " + table.hashtabLookup("key" + i));
        System.out.println("Поиск: " + table.hashtabLookup("key5"));
        table.hashtabDelete("key5");
        System.out.println("После удаления: " + table.hashtabLookup("key5"));
    }
}
