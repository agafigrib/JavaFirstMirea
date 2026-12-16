package ru.mirea.task31;

import java.nio.file.*;
import java.util.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("PROCS.TXT");
        if (!Files.exists(path)) path = Paths.get("src/ru/mirea/task31/PROCS.TXT");
        Tree23 tree = new Tree23();
        if (Files.exists(path)) {
            for (String line : Files.readAllLines(path))
                if (!line.trim().isEmpty()) tree.add(Processor.parse(line));
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Вариант печати (1-6):");
        int variant = Integer.parseInt(scanner.nextLine().trim());
        if (variant < 1 || variant > 6) return;
        System.out.println("L, D n, A n, S, E");
        while (scanner.hasNextLine()) {
            String[] cmd = scanner.nextLine().trim().split("\\s+");
            try {
                switch (cmd[0].toUpperCase(Locale.ROOT)) {
                    case "L":
                        tree.print(variant);
                        break;
                    case "D":
                        if (!tree.delete(Integer.parseInt(cmd[1])))
                            System.out.println("Запись не найдена");
                        break;
                    case "A":
                        int key = Integer.parseInt(cmd[1]);
                        if (tree.find(key) != null) {
                            System.out.println("Запись уже существует");
                            break;
                        }
                        System.out.println("Название, частота, кеш, шина, SPECint, SPECfp (через запятую):");
                        tree.add(Processor.parse(key + "," + scanner.nextLine()));
                        break;
                    case "S":
                        List<String> lines = new ArrayList<>();
                        for (Processor p : tree.records()) lines.add(p.toString());
                        Files.write(path, lines);
                        System.out.println("Сохранено");
                        break;
                    case "E":
                        return;
                    default:
                        System.out.println("Неизвестная команда");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                System.out.println("Ошибка ввода");
            }
        }
    }
}
