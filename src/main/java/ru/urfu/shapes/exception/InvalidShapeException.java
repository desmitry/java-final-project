package ru.urfu.shapes.exception;

// нарушено правило построения фигуры (неположительный размер, неравенство треугольника)
public class InvalidShapeException extends RuntimeException {

    public InvalidShapeException(String message) {
        super(message);
    }
}
