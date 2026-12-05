package ru.student.geometry;

public class Line implements Measurable {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = copy(start);
        this.end = copy(end);
    }

    public Line(int x1, int y1, int x2, int y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    // Точки всегда копируются: ни при создании, ни при установке, ни при получении
    // наружу не уходит ссылка на внутренний объект, значит две линии никогда
    // не будут ссылаться на одну и ту же Точку.
    private static Point copy(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("Точка не может быть null");
        }
        return new Point(p.getX(), p.getY());
    }

    public Point getStart() { return copy(start); }
    public Point getEnd() { return copy(end); }

    public void setStart(Point start) { this.start = copy(start); }
    public void setEnd(Point end) { this.end = copy(end); }

    public void setStart(int x, int y) { this.start = new Point(x, y); }
    public void setEnd(int x, int y) { this.end = new Point(x, y); }

    @Override
    public double getLength() {
        return start.distanceTo(end);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
