public class Main {
    public static void main(String[] args) {
        Line line = new Line(0, 0, 3, 4);                                      // 5
        Polyline polyline = new Polyline(new Point(0, 0), new Point(0, 10), new Point(10, 10));   // 20
        double total = Lengths.totalLength(line, polyline, new Line(0, 0, 0, 1));
        System.out.println("Суммарная длина: " + total);       // 26
    }
}
