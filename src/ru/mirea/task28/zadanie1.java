package ru.mirea.task28;

import java.util.*;

public class zadanie1 {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(Arrays.asList(5, 3, 1, 4, 2));
        TreeSet<Integer> sorted = new TreeSet<>(set);
        System.out.println(set);
        System.out.println(sorted);
    }
}
