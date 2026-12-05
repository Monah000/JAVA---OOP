public class Main {
    public static void main(String[] args) {
        Square a = new Square(0, 0, 1);
        Square b = new Square(10, 10, 2);
        Polyline extra = new Polyline(new Point(5, 5), new Point(6, 6));

        Polyline all = Polylines.union(a, b, extra);
        System.out.println(all);
        System.out.println("Точек: " + all.getPoints().length);
    }
}
