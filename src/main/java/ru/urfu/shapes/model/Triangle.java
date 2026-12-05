package ru.urfu.shapes.model;

import ru.urfu.shapes.exception.InvalidShapeException;

// треугольник из первых работ: стороны в массиве, площадь по формуле Герона
public class Triangle extends Shape {

    private final double[] sides;

    public Triangle(double a, double b, double c) {
        super(ShapeType.TRIANGLE);
        requirePositive(a, b, c);
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidShapeException("из сторон " + a + ", " + b + ", " + c + " нельзя построить треугольник");
        }
        sides = new double[] { a, b, c };
    }

    @Override
    public String getName() {
        return String.format("Треугольник %.1f×%.1f×%.1f", sides[0], sides[1], sides[2]);
    }

    @Override
    public double area() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - sides[0]) * (p - sides[1]) * (p - sides[2]));
    }

    @Override
    public double perimeter() {
        return sides[0] + sides[1] + sides[2];
    }

    @Override
    public double[] params() {
        return sides.clone();
    }
}
