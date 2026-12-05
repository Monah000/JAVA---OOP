public class Line {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Line(int x1, int y1, int x2, int y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    /** Расстояние между началом и концом, округлённое до целого. */
    public int getLength() {
        return (int) Math.round(start.distanceTo(end));
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
