package ru.mirea.task27;

import java.util.TreeSet;

public class zadanie4 {
    public static void main(String[] args) {
        TreeSet<Integer> queue = new TreeSet<>();
        for (int n : new int[]{8, 3, 5, 1, 9, 2, 10, 4, 7, 6})
            queue.add(n);
        for (int i = 0; i < 3; i++)
            System.out.println(queue.pollFirst());
    }
}
