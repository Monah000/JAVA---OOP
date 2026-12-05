public class Main {
    public static void main(String[] args) {
        Square square = new Square(new Point(5, 3), 23);
        System.out.println(square);

        Polyline polyline = square.getPolyline();
        System.out.println(polyline);
        System.out.println("Длина: " + polyline.getLength());

        Point[] points = polyline.getPoints();
        Point last = points[points.length - 1];
        last.setX(15);
        last.setY(25);

        System.out.println(polyline);
        System.out.println("Длина: " + polyline.getLength());
        System.out.println(square + " (сам квадрат не изменился)");
    }
}
