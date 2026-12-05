package ru.urfu.shapes.service;

import ru.urfu.shapes.exception.InvalidShapeException;
import ru.urfu.shapes.model.Circle;
import ru.urfu.shapes.model.Rectangle;
import ru.urfu.shapes.model.Shape;
import ru.urfu.shapes.model.ShapeType;
import ru.urfu.shapes.model.Triangle;

// создаёт фигуру нужного вида; используется и меню, и загрузкой из файла
public final class ShapeFactory {

    private ShapeFactory() {
    }

    public static Shape create(ShapeType type, double... params) {
        if (params.length != type.getParamCount()) {
            throw new InvalidShapeException(type.getTitle() + ": нужно параметров " + type.getParamCount()
                    + ", получено " + params.length);
        }
        return switch (type) {
            case TRIANGLE -> new Triangle(params[0], params[1], params[2]);
            case RECTANGLE -> new Rectangle(params[0], params[1]);
            case CIRCLE -> new Circle(params[0]);
        };
    }
}
