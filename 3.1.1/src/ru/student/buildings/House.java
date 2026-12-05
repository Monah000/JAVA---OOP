package ru.student.buildings;

public class House {
    private final int floors;

    public House(int floors) {
        if (floors <= 0) {
            throw new IllegalArgumentException("Количество этажей должно быть положительным, получено: " + floors);
        }
        this.floors = floors;
    }

    public int getFloors() {
        return floors;
    }

    @Override
    public String toString() {
        // 1, 21, 31... -> "этажом"; остальные -> "этажами"
        boolean one = floors % 10 == 1 && floors % 100 != 11;
        return "дом с " + floors + (one ? " этажом" : " этажами");
    }
}
