package ru.mirea.task30;

public class BinaryTree {
    private static class Node {
        int value;
        Node left, right;
        Node(int value) { this.value = value; }
    }

    private Node root;

    public void add(int value) { root = add(root, value); }

    private Node add(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = add(node.left, value);
        else if (value > node.value) node.right = add(node.right, value);
        return node;
    }

    public void delete(int value) { root = delete(root, value); }

    private Node delete(Node node, int value) {
        if (node == null) return null;
        if (value < node.value) node.left = delete(node.left, value);
        else if (value > node.value) node.right = delete(node.right, value);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node min = node.right;
            while (min.left != null) min = min.left;
            node.value = min.value;
            node.right = delete(node.right, min.value);
        }
        return node;
    }

    public boolean contains(int value) {
        Node node = root;
        while (node != null) {
            if (node.value == value) return true;
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    public int height() { return height(root); }

    private int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public void print() {
        print(root);
        System.out.println();
    }

    private void print(Node node) {
        if (node == null) return;
        print(node.left);
        System.out.print(node.value + " ");
        print(node.right);
    }

    public void clear() { root = null; }
}
