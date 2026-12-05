package ru.student.geometry;

import java.util.Arrays;

/** Одна, две или три координаты. */
public class Coordinates implements Characteristic {
    private final int[] values;

    public Coordinates(int... values) {
        if (values.length < 1 || values.length > 3) {
            throw new IllegalArgumentException("Координат должно быть от одной до трёх");
        }
        this.values = values.clone();
    }

    @Override
    public String describe() {
        return "координаты " + Arrays.toString(values);
    }
}
