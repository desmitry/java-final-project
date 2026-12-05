package ru.urfu.shapes.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import ru.urfu.shapes.exception.StorageException;
import ru.urfu.shapes.model.Shape;
import ru.urfu.shapes.model.ShapeReport;
import ru.urfu.shapes.model.ShapeType;
import ru.urfu.shapes.storage.CsvShapeStorage;

// коллекция фигур; после каждого изменения сохраняет её в файл
public class ShapeService {

    private final List<Shape> shapes = new ArrayList<>();
    private final CsvShapeStorage storage;

    public ShapeService(CsvShapeStorage storage) {
        this.storage = storage;
    }

    public void load() throws StorageException {
        shapes.clear();
        shapes.addAll(storage.load());
    }

    public void add(ShapeType type, double... params) throws StorageException {
        shapes.add(ShapeFactory.create(type, params));
        storage.save(shapes);
    }

    // номер берётся из списка, отсортированного по площади, как его видит пользователь
    public ShapeReport removeByRank(int rank) throws StorageException {
        Objects.checkIndex(rank, shapes.size());
        Shape shape = sortedShapes().get(rank);
        shapes.remove(shape);
        storage.save(shapes);
        return ShapeReport.of(shape);
    }

    public int count() {
        return shapes.size();
    }

    public List<ShapeReport> sortedReports() {
        List<ShapeReport> reports = new ArrayList<>();
        for (Shape shape : sortedShapes()) {
            reports.add(ShapeReport.of(shape));
        }
        return reports;
    }

    public Map<ShapeType, Integer> countByType() {
        Map<ShapeType, Integer> counts = new EnumMap<>(ShapeType.class);
        for (Shape shape : shapes) {
            counts.merge(shape.getType(), 1, Integer::sum);
        }
        return counts;
    }

    public double totalArea() {
        double sum = 0;
        for (Shape shape : shapes) {
            sum += shape.area();
        }
        return sum;
    }

    public ShapeReport largest() {
        return Collections.max(sortedReports());
    }

    private List<Shape> sortedShapes() {
        List<Shape> sorted = new ArrayList<>(shapes);
        sorted.sort((a, b) -> Double.compare(a.area(), b.area()));
        return sorted;
    }
}
