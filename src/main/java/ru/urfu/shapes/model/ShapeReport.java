package ru.urfu.shapes.model;

// неизменяемый снимок фигуры для вывода: сортируется по площади
public record ShapeReport(String name, ShapeType type, double area, double perimeter)
        implements Comparable<ShapeReport> {

    public static ShapeReport of(Shape shape) {
        return new ShapeReport(shape.getName(), shape.getType(), shape.area(), shape.perimeter());
    }

    @Override
    public int compareTo(ShapeReport other) {
        return Double.compare(area, other.area);
    }

    @Override
    public String toString() {
        return String.format("%-28s S = %10.4f   P = %9.4f", name, area, perimeter);
    }
}
