package ru.student.geometry;

public class Color implements Characteristic {
    private final String name;

    public Color(String name) {
        this.name = name;
    }

    @Override
    public String describe() {
        return "цвет " + name;
    }
}
