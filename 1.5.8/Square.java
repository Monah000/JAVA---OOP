public class Square {
    private Point topLeft;
    private int side;

    public Square(Point topLeft, int side) {
        this.topLeft = topLeft;
        this.side = side;
    }

    public Square(int x, int y, int side) {
        this(new Point(x, y), side);
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }

    /** Новая Ломаная по четырём углам: левый верхний, правый верхний, правый нижний, левый нижний. */
    public Polyline getPolyline() {
        int x = topLeft.getX();
        int y = topLeft.getY();
        return new Polyline(
                new Point(x, y),
                new Point(x + side, y),
                new Point(x + side, y + side),
                new Point(x, y + side));
    }
}
