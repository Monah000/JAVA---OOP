public class Main {
    public static void main(String[] args) {
        Polyline line = new Polyline(new Point(1, 5), new Point(2, 8), new Point(5, 3));
        System.out.println(line);
        System.out.println("Длина: " + line.getLength());

        line.add(new Point(5, 15), new Point(8, 10));
        System.out.println(line);
        System.out.println("Длина: " + line.getLength());
    }
}
