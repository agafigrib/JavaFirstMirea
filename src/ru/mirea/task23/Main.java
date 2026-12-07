package ru.mirea.task23;

interface TripleExpression {
    int evaluate(int x, int y, int z);
    default int evaluate(int x) { return evaluate(x, x, x); }
}

record Const(int value) implements TripleExpression {
    public int evaluate(int x, int y, int z) { return value; }
}

record Variable(String name) implements TripleExpression {
    public int evaluate(int x, int y, int z) {
        return switch (name) {
            case "x" -> x;
            case "y" -> y;
            case "z" -> z;
            default -> throw new IllegalArgumentException("Неизвестная переменная: " + name);
        };
    }

    public int evaluate(int x) { return x; }
}

abstract class Binary implements TripleExpression {
    private final TripleExpression left;
    private final TripleExpression right;

    Binary(TripleExpression left, TripleExpression right) {
        this.left = left;
        this.right = right;
    }

    public int evaluate(int x, int y, int z) {
        return apply(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    public int evaluate(int x) {
        return apply(left.evaluate(x), right.evaluate(x));
    }

    protected abstract int apply(int a, int b);
}

final class Add extends Binary {
    Add(TripleExpression a, TripleExpression b) { super(a, b); }
    protected int apply(int a, int b) { return Math.addExact(a, b); }
}

final class Subtract extends Binary {
    Subtract(TripleExpression a, TripleExpression b) { super(a, b); }
    protected int apply(int a, int b) { return Math.subtractExact(a, b); }
}

final class Multiply extends Binary {
    Multiply(TripleExpression a, TripleExpression b) { super(a, b); }
    protected int apply(int a, int b) { return Math.multiplyExact(a, b); }
}

final class Divide extends Binary {
    Divide(TripleExpression a, TripleExpression b) { super(a, b); }

    protected int apply(int a, int b) {
        if (b == 0) throw new ArithmeticException("division by zero");
        if (a == Integer.MIN_VALUE && b == -1) throw new ArithmeticException("overflow");
        return a / b;
    }
}

final class ExpressionParser {
    private String text;
    private int pos;

    public TripleExpression parse(String source) {
        text = source;
        pos = 0;
        TripleExpression result = sum();
        skipSpaces();
        if (pos != text.length()) throw error("Лишний символ");
        return result;
    }

    private TripleExpression sum() {
        TripleExpression result = product();
        while (true) {
            if (take('+')) result = new Add(result, product());
            else if (take('-')) result = new Subtract(result, product());
            else return result;
        }
    }

    private TripleExpression product() {
        TripleExpression result = unary();
        while (true) {
            if (take('*')) result = new Multiply(result, unary());
            else if (take('/')) result = new Divide(result, unary());
            else return result;
        }
    }

    private TripleExpression unary() {
        if (take('-')) {
            skipSpaces();
            if (digit()) return number(true);
            TripleExpression argument = unary();
            return (x, y, z) -> Math.negateExact(argument.evaluate(x, y, z));
        }
        if (take('(')) {
            TripleExpression result = sum();
            if (!take(')')) throw error("Ожидалась ')'");
            return result;
        }
        if (digit()) return number(false);
        if (pos < text.length() && "xyz".indexOf(text.charAt(pos)) >= 0) {
            return new Variable(String.valueOf(text.charAt(pos++)));
        }
        throw error("Ожидалось число, переменная или скобка");
    }

    private TripleExpression number(boolean negative) {
        int start = pos;
        while (digit()) pos++;
        try {
            return new Const(Integer.parseInt((negative ? "-" : "") + text.substring(start, pos)));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Число вне диапазона int, позиция " + (start + 1));
        }
    }

    private boolean digit() {
        return pos < text.length() && text.charAt(pos) >= '0' && text.charAt(pos) <= '9';
    }

    private void skipSpaces() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) pos++;
    }

    private boolean take(char expected) {
        skipSpaces();
        if (pos >= text.length() || text.charAt(pos) != expected) return false;
        pos++;
        return true;
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException(message + ", позиция " + (pos + 1));
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length > 1) {
                System.out.println("Укажите один целочисленный аргумент x. Пример: 5");
                return;
            }
            if (args.length == 1) {
                int value = Integer.parseInt(args[0]);
                Variable x = new Variable("x");
                TripleExpression polynomial = new Add(
                        new Subtract(new Multiply(x, x), new Multiply(new Const(2), x)),
                        new Const(1));
                System.out.println("x² − 2x + 1 при x = " + value + ": " + polynomial.evaluate(value));
                return;
            }

            TripleExpression expression = new ExpressionParser().parse(
                    "1000000*x*x*x*x*x/(x-1)");
            System.out.println("Задание 3: чтобы вычислить x² − 2x + 1, укажите x в аргументах запуска. Пример: 5.");
            System.out.println("Задание 4: готовая таблица для 1000000*x*x*x*x*x/(x-1).");
            System.out.printf("%2s  %s%n", "x", "f");
            for (int x = 0; x <= 10; x++) {
                try {
                    System.out.printf("%2d  %d%n", x, expression.evaluate(x, 0, 0));
                } catch (ArithmeticException e) {
                    String message = "division by zero".equals(e.getMessage())
                            ? e.getMessage() : "overflow";
                    System.out.printf("%2d  %s%n", x, message);
                }
            }
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
