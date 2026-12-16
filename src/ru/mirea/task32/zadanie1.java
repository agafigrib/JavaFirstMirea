package ru.mirea.task32;

import java.util.Arrays;
import java.util.Scanner;

public class zadanie1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 1) return;
        int[] a = new int[n];
        int[] direction = new int[n + 1];
        Arrays.fill(direction, -1);
        for (int i = 0; i < n; i++) a[i] = i + 1;
        System.out.println(Arrays.toString(a));
        while (true) {
            int mobile = 0, index = -1;
            for (int i = 0; i < n; i++) {
                int j = i + direction[a[i]];
                if (j >= 0 && j < n && a[i] > a[j] && a[i] > mobile) {
                    mobile = a[i];
                    index = i;
                }
            }
            if (index == -1) break;
            int j = index + direction[mobile];
            a[index] = a[j];
            a[j] = mobile;
            for (int k = mobile + 1; k <= n; k++) direction[k] *= -1;
            System.out.println(Arrays.toString(a));
        }
    }
}
