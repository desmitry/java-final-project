package ru.urfu.shapes.model;

public class Rectangle extends Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        super(ShapeType.RECTANGLE);
        requirePositive(width, height);
        this.width = width;
        this.height = height;
    }

    @Override
    public String getName() {
        return String.format("Прямоугольник %.1f×%.1f", width, height);
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public double[] params() {
        return new double[] { width, height };
    }
}
