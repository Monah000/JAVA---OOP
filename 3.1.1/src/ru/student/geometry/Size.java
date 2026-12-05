package ru.student.geometry;

public class Size implements Characteristic {
    private final double size;

    public Size(double size) {
        this.size = size;
    }

    @Override
    public String describe() {
        return "размер " + size;
    }
}
