package ru.student.geometry;

/** Пример новой характеристики, добавленной без изменения Точки. */
public class Border implements Characteristic {
    private final String color;
    private final String shape;

    public Border(String color, String shape) {
        this.color = color;
        this.shape = shape;
    }

    @Override
    public String describe() {
        return "ободок (" + color + ") в форме " + shape;
    }
}
