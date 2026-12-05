package ru.urfu.shapes.app;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import ru.urfu.shapes.exception.InvalidShapeException;
import ru.urfu.shapes.exception.StorageException;
import ru.urfu.shapes.model.ShapeReport;
import ru.urfu.shapes.model.ShapeType;
import ru.urfu.shapes.service.ShapeService;

public class ConsoleMenu {

    private static final int EXIT = 0;
    private static final int LAST_ITEM = 4;

    private final InputReader input;
    private final ShapeService service;

    public ConsoleMenu(InputReader input, ShapeService service) {
        this.input = input;
        this.service = service;
    }

    public void run() {
        if (!load()) {
            return;
        }
        try {
            int choice;
            do {
                printMenu();
                choice = input.readInt("Выберите пункт: ", EXIT, LAST_ITEM);
                handle(choice);
            } while (choice != EXIT);
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Ввод закончился, программа завершена");
        }
    }

    // при повреждённом файле не работаем дальше, иначе первое сохранение затрёт данные
    private boolean load() {
        try {
            service.load();
            System.out.println("Загружено фигур: " + service.count());
            return true;
        } catch (StorageException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
            System.out.println("Исправьте или удалите файл и запустите программу снова");
            return false;
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Показать фигуры (по площади)");
        System.out.println("2. Добавить фигуру");
        System.out.println("3. Удалить фигуру");
        System.out.println("4. Статистика");
        System.out.println("0. Выход");
    }

    private void handle(int choice) {
        switch (choice) {
            case 1 -> showShapes();
            case 2 -> addShape();
            case 3 -> removeShape();
            case 4 -> showStatistics();
            default -> System.out.println("До свидания!");
        }
    }

    private void showShapes() {
        List<ShapeReport> reports = service.sortedReports();
        if (reports.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        for (int i = 0; i < reports.size(); i++) {
            System.out.printf("%2d) %s%n", i + 1, reports.get(i));
        }
    }

    private void addShape() {
        ShapeType type = chooseType();
        double[] params = new double[type.getParamCount()];
        for (int i = 0; i < params.length; i++) {
            params[i] = input.readPositiveDouble(type.getParamNames()[i] + ": ");
        }
        try {
            service.add(type, params);
            System.out.println("Фигура добавлена и сохранена");
        } catch (InvalidShapeException e) {
            System.out.println("Фигура не добавлена: " + e.getMessage());
        } catch (StorageException e) {
            System.out.println("Фигура добавлена, но не сохранена: " + e.getMessage());
        }
    }

    private ShapeType chooseType() {
        ShapeType[] types = ShapeType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s%n", i + 1, types[i].getTitle());
        }
        return types[input.readInt("Тип фигуры: ", 1, types.length) - 1];
    }

    private void removeShape() {
        showShapes();
        if (service.count() == 0) {
            return;
        }
        int number = input.readInt("Номер фигуры для удаления (0 - отмена): ", 0, Integer.MAX_VALUE);
        if (number == 0) {
            return;
        }
        try {
            ShapeReport removed = service.removeByRank(number - 1);
            System.out.println("Удалено: " + removed.name());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Нет фигуры с номером " + number);
        } catch (StorageException e) {
            System.out.println("Фигура удалена, но изменения не сохранены: " + e.getMessage());
        }
    }

    private void showStatistics() {
        if (service.count() == 0) {
            System.out.println("Список пуст");
            return;
        }
        System.out.println("Всего фигур: " + service.count());
        for (Map.Entry<ShapeType, Integer> entry : service.countByType().entrySet()) {
            System.out.printf("  %s: %d%n", entry.getKey().getTitle(), entry.getValue());
        }
        System.out.printf("Суммарная площадь: %.4f%n", service.totalArea());
        System.out.println("Самая большая: " + service.largest().name());
    }
}
