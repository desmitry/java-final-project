package ru.urfu.shapes.model;

import java.util.Arrays;
import java.util.Objects;

import ru.urfu.shapes.exception.InvalidShapeException;

// общий тип для всех фигур из практических работ 4-5: каждая умеет считать площадь и периметр по-своему,
// сравнивается по площади, а равна другой фигуре того же вида с теми же размерами
public abstract class Shape implements Comparable<Shape> {

    private final ShapeType type;

    protected Shape(ShapeType type) {
        this.type = type;
    }

    public ShapeType getType() {
        return type;
    }

    public abstract String getName();

    public abstract double area();

    public abstract double perimeter();

    // параметры в том порядке, в котором их спрашивает меню и пишет файл
    public abstract double[] params();

    @Override
    public int compareTo(Shape other) {
        return Double.compare(area(), other.area());
    }

    @Override
    public String toString() {
        return getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Arrays.equals(params(), ((Shape) o).params());
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, Arrays.hashCode(params()));
    }

    protected static void requirePositive(double... values) {
        for (double value : values) {
            if (!(value > 0) || !Double.isFinite(value)) {
                throw new InvalidShapeException("размеры должны быть положительными, получено " + value);
            }
        }
    }
}
