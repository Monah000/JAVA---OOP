package ru.student.geometry;

import java.util.Arrays;

public class Polyline implements Measurable, PolylineSource {
    private Point[] points;

    public Polyline() {
        this.points = new Point[0];
    }

    public Polyline(Point... points) {
        this.points = points.clone();
    }

    /** Добавляет точки: создаётся новый массив из старых и новых значений. */
    public void add(Point... more) {
        Point[] result = Arrays.copyOf(points, points.length + more.length);
        System.arraycopy(more, 0, result, points.length, more.length);
        this.points = result;
    }

    /** Копия массива (сами Точки - те же объекты). */
    public Point[] getPoints() {
        return points.clone();
    }

    @Override
    public Polyline getPolyline() {
        return new Polyline(points);
    }

    @Override
    public double getLength() {
        double sum = 0;
        for (int i = 1; i < points.length; i++) {
            sum += points[i - 1].distanceTo(points[i]);
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Линия [");
        for (int i = 0; i < points.length; i++) {
            if (i > 0) sb.append(',');
            sb.append(points[i]);
        }
        return sb.append(']').toString();
    }
}
