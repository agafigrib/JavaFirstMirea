package ru.mirea.task29;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] g = new int[n][n];
        int inf = 1000000000;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                int w = scanner.nextInt();
                g[i][j] = i == j ? 0 : (w == 0 ? inf : w);
            }
        // Алгоритм Флойда — Уоршелла.
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print((g[i][j] == inf ? 0 : g[i][j]) + " ");
            System.out.println();
        }
    }
}
