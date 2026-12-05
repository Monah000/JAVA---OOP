public class Main {
    public static void main(String[] args) {
        Point[] square = {new Point(0, 0), new Point(0, 10), new Point(10, 10), new Point(10, 0)};

        Polyline open = new Polyline(square);
        Polyline closed = new ClosedPolyline(square);

        System.out.println(open + " длина " + open.getLength());
        System.out.println(closed + " длина " + closed.getLength());

        closed.add(new Point(5, 15));       // всё остальное работает как у обычной Ломаной
        System.out.println(closed + " длина " + closed.getLength());
    }
}
