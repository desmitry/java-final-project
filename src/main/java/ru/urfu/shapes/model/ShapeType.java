package ru.urfu.shapes.model;

// виды фигур; у каждого свои названия параметров, по ним меню спрашивает размеры
public enum ShapeType {
    TRIANGLE("Треугольник", "Сторона a", "Сторона b", "Сторона c"),
    RECTANGLE("Прямоугольник", "Ширина", "Высота"),
    CIRCLE("Круг", "Радиус");

    private final String title;
    private final String[] paramNames;

    ShapeType(String title, String... paramNames) {
        this.title = title;
        this.paramNames = paramNames;
    }

    public String getTitle() {
        return title;
    }

    public String[] getParamNames() {
        return paramNames.clone();
    }

    public int getParamCount() {
        return paramNames.length;
    }
}
