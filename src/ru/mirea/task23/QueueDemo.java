package ru.mirea.task23;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

// Инвариант: size >= 0, элементы идут от старого к новому.
interface Queue {
    // Предусловие: value != null. После вызова он в конце, размер +1.
    void enqueue(Object value);
    // Предусловие: очередь непуста. Возвращает начало, очередь не меняется.
    Object element();
    // Предусловие: очередь непуста. Удаляет и возвращает начало, размер -1.
    Object dequeue();
    int size();
    boolean isEmpty();
    // После вызова размер равен нулю.
    void clear();
}

abstract class AbstractQueue implements Queue {
    protected int size;

    public final void enqueue(Object value) {
        addLast(Objects.requireNonNull(value));
        size++;
    }

    public final Object element() {
        if (isEmpty()) throw new NoSuchElementException("Очередь пуста");
        return first();
    }

    public final Object dequeue() {
        Object value = element();
        removeFirst();
        size--;
        return value;
    }

    public final int size() { return size; }
    public final boolean isEmpty() { return size == 0; }

    public final void clear() {
        clearStorage();
        size = 0;
    }

    protected abstract void addLast(Object value);
    protected abstract Object first();
    protected abstract void removeFirst();
    protected abstract void clearStorage();
}

final class ArrayQueue extends AbstractQueue {
    // Инвариант: 0 <= size <= data.length.
    // Элемент с номером i хранится в data[(head + i) % data.length].
    private Object[] data = new Object[4];
    private int head;

    protected void addLast(Object value) {
        if (size == data.length) {
            Object[] larger = new Object[data.length * 2];
            for (int i = 0; i < size; i++) {
                larger[i] = data[(head + i) % data.length];
            }
            data = larger;
            head = 0;
        }
        data[(head + size) % data.length] = value;
    }

    protected Object first() { return data[head]; }

    protected void removeFirst() {
        data[head] = null;
        head = (head + 1) % data.length;
    }

    protected void clearStorage() {
        Arrays.fill(data, null);
        head = 0;
    }
}

final class ArrayQueueModule {
    private static final ArrayQueue QUEUE = new ArrayQueue();
    private ArrayQueueModule() {}

    public static void enqueue(Object value) { QUEUE.enqueue(value); }
    public static Object element() { return QUEUE.element(); }
    public static Object dequeue() { return QUEUE.dequeue(); }
    public static int size() { return QUEUE.size(); }
    public static boolean isEmpty() { return QUEUE.isEmpty(); }
    public static void clear() { QUEUE.clear(); }
}

final class ArrayQueueADT {
    private final ArrayQueue queue = new ArrayQueue();

    public static void enqueue(ArrayQueueADT q, Object value) { q.queue.enqueue(value); }
    public static Object element(ArrayQueueADT q) { return q.queue.element(); }
    public static Object dequeue(ArrayQueueADT q) { return q.queue.dequeue(); }
    public static int size(ArrayQueueADT q) { return q.queue.size(); }
    public static boolean isEmpty(ArrayQueueADT q) { return q.queue.isEmpty(); }
    public static void clear(ArrayQueueADT q) { q.queue.clear(); }
}

final class LinkedQueue extends AbstractQueue {
    private static final class Node {
        final Object value;
        Node next;

        Node(Object value) { this.value = value; }
    }

    // Инвариант: у пустой очереди обе ссылки равны null.
    private Node head;
    private Node tail;

    protected void addLast(Object value) {
        Node node = new Node(value);
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
    }

    protected Object first() { return head.value; }

    protected void removeFirst() {
        head = head.next;
        if (head == null) tail = null;
    }

    protected void clearStorage() {
        head = tail = null;
    }
}

public class QueueDemo {
    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Проверка очереди не прошла");
    }

    private static void testQueue(Queue queue) {
        for (int i = 0; i < 4; i++) queue.enqueue(i);
        check(queue.dequeue().equals(0));
        check(queue.dequeue().equals(1));
        for (int i = 4; i < 10; i++) queue.enqueue(i);
        check(queue.size() == 8 && queue.element().equals(2));
        for (int i = 2; i < 10; i++) check(queue.dequeue().equals(i));
        check(queue.isEmpty());
        try {
            queue.dequeue();
            throw new AssertionError("Пустая очередь вернула элемент");
        } catch (NoSuchElementException expected) {
            queue.enqueue(42);
            queue.clear();
            check(queue.isEmpty());
        }
    }

    public static void main(String[] args) {
        System.out.println("Проверка очередей. Ввод с клавиатуры не нужен.");
        System.out.println("Проверяем порядок: кто добавлен раньше, тот выходит первым.");
        testQueue(new ArrayQueue());
        System.out.println("ArrayQueue: порядок, расширение массива и очистка проверены.");
        testQueue(new LinkedQueue());
        System.out.println("LinkedQueue: добавление, удаление и очистка проверены.");
        ArrayQueueModule.enqueue("A");
        ArrayQueueModule.enqueue("B");
        check(ArrayQueueModule.size() == 2 && ArrayQueueModule.element().equals("A"));
        check(ArrayQueueModule.dequeue().equals("A"));
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty());
        System.out.println("ArrayQueueModule: проверена общая очередь.");

        ArrayQueueADT first = new ArrayQueueADT();
        ArrayQueueADT second = new ArrayQueueADT();
        ArrayQueueADT.enqueue(first, 1);
        ArrayQueueADT.enqueue(second, 2);
        check(ArrayQueueADT.size(first) == 1 && ArrayQueueADT.element(first).equals(1));
        check(ArrayQueueADT.dequeue(first).equals(1) && ArrayQueueADT.isEmpty(first));
        check(ArrayQueueADT.element(second).equals(2));
        ArrayQueueADT.clear(second);
        check(ArrayQueueADT.isEmpty(second));
        System.out.println("ArrayQueueADT: проверены две независимые очереди.");
        System.out.println("Тесты пройдены");
    }
}
