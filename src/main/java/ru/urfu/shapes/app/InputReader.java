package ru.urfu.shapes.app;

import java.util.NoSuchElementException;
import java.util.Scanner;

// чтение с консоли с проверкой: спрашивает заново, пока ввод не корректен
public class InputReader {

    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Нужно число от %d до %d%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Это не целое число: " + line);
            }
        }
    }

    public double readPositiveDouble(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                double value = Double.parseDouble(line.replace(',', '.'));
                if (value > 0 && Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Значение должно быть положительным");
            } catch (NumberFormatException e) {
                System.out.println("Это не число: " + line);
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("ввод закончился");
        }
        return scanner.nextLine().trim();
    }
}
