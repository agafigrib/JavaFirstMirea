package ru.mirea.task31;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Tree23 {
    private static class Node {
        Processor data;
        List<Node> children = new ArrayList<>();
        Node(Processor data) { this.data = data; }
        boolean leaf() { return data != null; }
        int min() { return leaf() ? data.key : children.get(0).min(); }
        String label() {
            if (leaf()) return String.valueOf(data.key);
            return children.get(1).min() + " "
                    + (children.size() == 3 ? children.get(2).min() : "-");
        }
    }

    private Node root;

    private int index(Node node, int key) {
        int i = 0;
        while (i + 1 < node.children.size()
                && key >= node.children.get(i + 1).min()) i++;
        return i;
    }

    public Processor find(int key) {
        Node node = root;
        while (node != null && !node.leaf())
            node = node.children.get(index(node, key));
        return node != null && node.data.key == key ? node.data : null;
    }

    public boolean add(Processor data) {
        if (find(data.key) != null) return false;
        Node leaf = new Node(data);
        if (root == null) root = leaf;
        else {
            Node right = insert(root, leaf);
            if (right != null) {
                Node parent = new Node(null);
                if (root.min() < right.min()) {
                    parent.children.add(root);
                    parent.children.add(right);
                } else {
                    parent.children.add(right);
                    parent.children.add(root);
                }
                root = parent;
            }
        }
        return true;
    }

    // Возвращаем вторую вершину при расщеплении.
    private Node insert(Node node, Node leaf) {
        if (node.leaf()) return leaf;
        int i = index(node, leaf.data.key);
        Node right = insert(node.children.get(i), leaf);
        if (right != null) {
            node.children.add(right);
            node.children.sort((a, b) -> Integer.compare(a.min(), b.min()));
        }
        if (node.children.size() <= 3) return null;
        Node other = new Node(null);
        while (node.children.size() > 2)
            other.children.add(node.children.remove(2));
        return other;
    }

    public boolean delete(int key) {
        if (find(key) == null) return false;
        if (root.leaf()) root = null;
        else {
            remove(root, key);
            if (root.children.size() == 1) root = root.children.get(0);
        }
        return true;
    }

    private void remove(Node node, int key) {
        int i = index(node, key);
        Node child = node.children.get(i);
        if (child.leaf()) {
            node.children.remove(i);
            return;
        }
        remove(child, key);
        if (child.children.size() != 1) return;
        Node left = i > 0 ? node.children.get(i - 1) : null;
        Node right = i + 1 < node.children.size() ? node.children.get(i + 1) : null;
        // Переливание из соседней вершины.
        if (left != null && left.children.size() == 3) {
            child.children.add(0, left.children.remove(2));
        } else if (right != null && right.children.size() == 3) {
            child.children.add(right.children.remove(0));
        } else if (left != null) {
            left.children.addAll(child.children);
            node.children.remove(i);
        } else if (right != null) {
            child.children.addAll(right.children);
            node.children.remove(i + 1);
        }
    }

    private static class Visit {
        Node node;
        int level;
        boolean expanded;
        Visit(Node node, int level, boolean expanded) {
            this.node = node;
            this.level = level;
            this.expanded = expanded;
        }
    }

    private void show(Visit v, boolean levels) {
        System.out.println(v.node.label() + (levels ? " (уровень " + v.level + ")" : ""));
    }

    // Все шесть вариантов печати, обход без рекурсии.
    public void print(int variant) {
        if (root == null) return;
        if (variant == 1 || variant == 2) {
            List<List<Visit>> levels = new ArrayList<>();
            Deque<Visit> queue = new ArrayDeque<>();
            queue.add(new Visit(root, 1, false));
            while (!queue.isEmpty()) {
                Visit v = queue.removeFirst();
                if (levels.size() < v.level) levels.add(new ArrayList<>());
                levels.get(v.level - 1).add(v);
                for (Node c : v.node.children)
                    queue.addLast(new Visit(c, v.level + 1, false));
            }
            for (int i = 0; i < levels.size(); i++) {
                int j = variant == 1 ? levels.size() - 1 - i : i;
                for (Visit v : levels.get(j)) System.out.print(v.node.label() + ", ");
                System.out.println();
            }
            return;
        }
        boolean post = variant == 3 || variant == 5;
        Deque<Visit> stack = new ArrayDeque<>();
        stack.push(new Visit(root, 1, false));
        while (!stack.isEmpty()) {
            Visit v = stack.pop();
            if (v.expanded || !post) show(v, variant >= 5);
            if (v.expanded) continue;
            if (post) stack.push(new Visit(v.node, v.level, true));
            for (int i = v.node.children.size() - 1; i >= 0; i--)
                stack.push(new Visit(v.node.children.get(i), v.level + 1, false));
        }
    }

    public List<Processor> records() {
        List<Processor> list = new ArrayList<>();
        collect(root, list);
        return list;
    }

    private void collect(Node node, List<Processor> list) {
        if (node == null) return;
        if (node.leaf()) list.add(node.data);
        else for (Node child : node.children) collect(child, list);
    }
}
