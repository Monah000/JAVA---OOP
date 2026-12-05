package ru.student.shapes;

/** Квадрат - частный случай (неизменяемого) прямоугольника. */
public class Square extends Rectangle {
    private final double side;

    public Square(double side) {
        super(side, side);
        this.side = side;
    }

    @Override
    public String toString() {
        return "Квадрат со стороной " + side;
    }
}
