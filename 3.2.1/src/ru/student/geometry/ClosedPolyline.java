package ru.student.geometry;

/** Замкнутая ломаная: последняя точка соединена с первой. */
public class ClosedPolyline extends Polyline {

    public ClosedPolyline() {
        super();
    }

    public ClosedPolyline(Point... points) {
        super(points);
    }

    @Override
    public double getLength() {
        Point[] p = getPoints();
        double length = super.getLength();
        if (p.length > 2) {
            length += p[p.length - 1].distanceTo(p[0]);
        }
        return length;
    }
}
