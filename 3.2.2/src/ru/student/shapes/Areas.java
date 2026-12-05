package ru.student.shapes;

public class Areas {
    private Areas() { }

    /** Общая площадь без учёта перекрытий. */
    public static double totalArea(Shape... shapes) {
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.area();
        }
        return sum;
    }
}
