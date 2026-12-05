package ru.urfu.shapes.model;

public class Circle extends Shape {

    private final double radius;

    public Circle(double radius) {
        super(ShapeType.CIRCLE);
        requirePositive(radius);
        this.radius = radius;
    }

    @Override
    public String getName() {
        return String.format("Круг r = %.1f", radius);
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double[] params() {
        return new double[] { radius };
    }
}
