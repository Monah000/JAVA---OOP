package ru.student.geometry;

public class Square implements PolylineSource {
    private Point topLeft;
    private int side;

    public Square(Point topLeft, int side) {
        setTopLeft(topLeft);
        setSide(side);
    }

    public Square(int x, int y, int side) {
        this(new Point(x, y), side);
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата должна быть больше нуля, получено: " + side);
        }
        this.side = side;
    }

    public Point getTopLeft() {
        return new Point(topLeft.getX(), topLeft.getY());
    }

    public void setTopLeft(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("Точка не может быть null");
        }
        this.topLeft = new Point(p.getX(), p.getY());
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }

    @Override
    public Polyline getPolyline() {
        int x = topLeft.getX();
        int y = topLeft.getY();
        return new ClosedPolyline(
                new Point(x, y),
                new Point(x + side, y),
                new Point(x + side, y + side),
                new Point(x, y + side));
    }
}
