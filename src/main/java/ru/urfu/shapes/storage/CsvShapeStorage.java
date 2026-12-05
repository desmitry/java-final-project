package ru.urfu.shapes.storage;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import ru.urfu.shapes.exception.InvalidShapeException;
import ru.urfu.shapes.exception.StorageException;
import ru.urfu.shapes.model.Shape;
import ru.urfu.shapes.model.ShapeType;
import ru.urfu.shapes.service.ShapeFactory;

// хранит фигуры в CSV: тип и до трёх размеров в строке
public class CsvShapeStorage {

    private static final String TYPE = "type";
    private static final String[] HEADERS = { TYPE, "p1", "p2", "p3" };
    private static final CSVFormat WRITE_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(HEADERS)
            .build();
    private static final CSVFormat READ_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(HEADERS)
            .setSkipHeaderRecord(true)
            .build();

    private final Path file;

    public CsvShapeStorage(Path file) {
        this.file = file;
    }

    public List<Shape> load() throws StorageException {
        List<Shape> shapes = new ArrayList<>();
        if (Files.notExists(file)) {
            return shapes;
        }
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            for (CSVRecord row : READ_FORMAT.parse(reader)) {
                shapes.add(parse(row));
            }
        } catch (IOException e) {
            throw new StorageException("не удалось прочитать " + file, e);
        }
        return shapes;
    }

    public void save(List<Shape> shapes) throws StorageException {
        try (Writer writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8);
                CSVPrinter printer = new CSVPrinter(writer, WRITE_FORMAT)) {
            for (Shape shape : shapes) {
                printer.printRecord(toRow(shape));
            }
        } catch (IOException e) {
            throw new StorageException("не удалось записать " + file, e);
        }
    }

    private Shape parse(CSVRecord row) throws StorageException {
        try {
            ShapeType type = ShapeType.valueOf(row.get(TYPE));
            double[] params = new double[type.getParamCount()];
            for (int i = 0; i < params.length; i++) {
                params[i] = Double.parseDouble(row.get(i + 1));
            }
            return ShapeFactory.create(type, params);
        } catch (IllegalArgumentException | IllegalStateException | ArrayIndexOutOfBoundsException
                | InvalidShapeException e) {
            throw new StorageException("строка " + row.getRecordNumber() + " в " + file + " повреждена: "
                    + e.getMessage(), e);
        }
    }

    private List<String> toRow(Shape shape) {
        List<String> row = new ArrayList<>();
        row.add(shape.getType().name());
        for (double param : shape.params()) {
            row.add(Double.toString(param));
        }
        while (row.size() < HEADERS.length) {
            row.add("");
        }
        return row;
    }
}
