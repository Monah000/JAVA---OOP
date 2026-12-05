public class Main {
    public static void main(String[] args) {
        Square square = new Square(0, 0, 10);
        Polyline polyline = square.getPolyline();          // сигнатура прежняя
        System.out.println(polyline.getClass().getSimpleName());
        System.out.println(polyline);
        System.out.println("Длина: " + polyline.getLength());   // периметр 40
    }
}
