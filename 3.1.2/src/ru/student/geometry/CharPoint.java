package ru.student.geometry;

import java.util.ArrayList;
import java.util.List;

/** Точка с произвольным набором характеристик. */
public class CharPoint {
    private final List<Characteristic> characteristics = new ArrayList<>();

    public CharPoint(Characteristic... characteristics) {
        for (Characteristic c : characteristics) {
            this.characteristics.add(c);
        }
    }

    public void add(Characteristic c) {
        characteristics.add(c);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Точка (");
        for (int i = 0; i < characteristics.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(characteristics.get(i).describe());
        }
        return sb.append(')').toString();
    }
}
