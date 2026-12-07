package ru.mirea.task22;

import java.awt.BorderLayout;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import javax.swing.*;

public class RpnCalculator {
    private static final String INPUT_HINT =
            "Разделяйте числа и знаки пробелами. Знак пишите после двух чисел.";
    private static final String EXAMPLE = "Пример: 2 3 + → 5";

    public static double evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("Введите выражение");
        }

        Deque<Double> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (token.length() == 1 && "+-*/".contains(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Не хватает чисел для " + token);
                }
                double right = stack.pop();
                double left = stack.pop();
                if (token.equals("/") && right == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                stack.push(switch (token) {
                    case "+" -> left + right;
                    case "-" -> left - right;
                    case "*" -> left * right;
                    default -> left / right;
                });
            } else {
                try {
                    double number = Double.parseDouble(token);
                    if (!Double.isFinite(number)) {
                        throw new IllegalArgumentException("Недопустимое число: " + token);
                    }
                    stack.push(number);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неизвестный элемент: " + token);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("В выражении остались лишние числа");
        }
        double result = stack.pop();
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Результат слишком велик");
        }
        return result;
    }

    private static void runGui() {
        JFrame window = new JFrame("Калькулятор ОПН");
        JTextField input = new JTextField("2 3 +", 24);
        JButton calculate = new JButton("Вычислить");
        JLabel output = new JLabel("Нажмите «Вычислить» или Enter");
        JPanel form = new JPanel(new BorderLayout(6, 6));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel fields = new JPanel(new BorderLayout(6, 6));
        fields.add(new JLabel(EXAMPLE + ". " + INPUT_HINT), BorderLayout.NORTH);
        fields.add(input, BorderLayout.CENTER);
        fields.add(calculate, BorderLayout.EAST);
        form.add(fields, BorderLayout.CENTER);
        form.add(output, BorderLayout.SOUTH);

        // Контроллер передаёт ввод модели и показывает результат.
        calculate.addActionListener(event -> {
            try {
                output.setText("Результат: " + evaluate(input.getText()));
            } catch (IllegalArgumentException | ArithmeticException e) {
                output.setText(e.getMessage());
            }
        });
        window.getRootPane().setDefaultButton(calculate);
        window.setContentPane(form);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private static void selfTest() {
        if (evaluate("10 2 / 3 -") != 2 || evaluate("-2 3 *") != -6
                || evaluate("2 3 * 4 5 * +") != 26) {
            throw new AssertionError("Ошибка расчёта");
        }
        for (String invalid : new String[]{"", "1 2 + *", "1 2", "2 0 /", "2 abc +"}) {
            try {
                evaluate(invalid);
                throw new AssertionError("Принято ошибочное выражение: " + invalid);
            } catch (IllegalArgumentException | ArithmeticException expected) {
                // Проверяем, что ошибка ввода обработана.
            }
        }
        System.out.println("Тесты пройдены");
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--gui")) {
            SwingUtilities.invokeLater(RpnCalculator::runGui);
        } else if (args.length > 0 && args[0].equals("--test")) {
            selfTest();
        } else {
            Scanner input = new Scanner(System.in);
            System.out.println("Калькулятор обратной польской записи");
            System.out.println(INPUT_HINT);
            System.out.println(EXAMPLE + " (обычная запись: 2 + 3)");
            System.out.println("Знаки: +, -, *, /. Дробные числа вводите через точку.");
            System.out.print("Введите выражение и нажмите Enter: ");
            System.out.flush();
            if (input.hasNextLine()) {
                try {
                    System.out.println("Результат: " + evaluate(input.nextLine()));
                } catch (IllegalArgumentException | ArithmeticException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }
}
