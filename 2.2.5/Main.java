public class Main {
    public static void main(String[] args) {
        System.out.println(new CharPoint(new Coordinates(3), new Color("красный")));
        System.out.println(new CharPoint(new Coordinates(4, 2, 5), new Size(20)));
        System.out.println(new CharPoint(new Coordinates(7, 7), new Color("жёлтый"), new Border("красный", "котёнка")));

        // Точки 2D и 3D из задачи 2.1.5 остались как были
        System.out.println(new Point(1, 2) + " " + new Point3D(1, 2, 3));
    }
}
