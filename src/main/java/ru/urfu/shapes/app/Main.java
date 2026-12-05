package ru.urfu.shapes.app;

import java.nio.file.Path;
import java.util.Scanner;

import ru.urfu.shapes.service.ShapeService;
import ru.urfu.shapes.storage.CsvShapeStorage;

public class Main {

    private static final String DEFAULT_FILE = "shapes.csv";

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : DEFAULT_FILE);
        Scanner scanner = new Scanner(System.in);
        ShapeService service = new ShapeService(new CsvShapeStorage(file));
        new ConsoleMenu(new InputReader(scanner), service).run();
    }
}
