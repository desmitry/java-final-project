package ru.urfu.shapes.model;

import ru.urfu.shapes.exception.InvalidShapeException;

// общий тип для всех фигур: каждая умеет считать площадь и периметр по-своему
public abstract class Shape {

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

    protected static void requirePositive(double... values) {
        for (double value : values) {
            if (!(value > 0) || !Double.isFinite(value)) {
                throw new InvalidShapeException("размеры должны быть положительными, получено " + value);
            }
        }
    }
}
