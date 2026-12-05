package ru.student.geometry;

public class Lengths {
    private Lengths() { }

    public static double totalLength(Measurable... items) {
        double sum = 0;
        for (Measurable m : items) {
            sum += m.getLength();
        }
        return sum;
    }
}
