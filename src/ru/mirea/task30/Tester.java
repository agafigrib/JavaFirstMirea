package ru.mirea.task30;

public class Tester {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        for (int n : new int[]{8, 3, 10, 1, 6, 14, 4, 7, 13, 9})
            tree.add(n);
        System.out.println("Исходное дерево:");
        tree.print();
        tree.delete(3);
        System.out.println("После удаления 3:");
        tree.print();
        tree.clear();
        System.out.println("Высота пустого дерева: " + tree.height());

        for (int i = 1; i <= 64; i += 2) tree.add(i);
        for (int i = 2; i <= 64; i += 2) tree.add(i);
        System.out.println("Высота первого дерева (в узлах): " + tree.height());
        tree.clear();
        tree.add(32);
        tree.add(16);
        tree.add(48);
        for (int i = 1; i <= 64; i += 2) tree.add(i);
        for (int i = 2; i <= 64; i += 2) tree.add(i);
        System.out.println("Высота второго дерева (в узлах): " + tree.height());
        tree.clear();
    }
}
