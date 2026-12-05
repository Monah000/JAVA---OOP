public class Main {
    public static void main(String[] args) {
        Point p = new Point(1, 2);
        Point3D q = new Point3D(1, 2, 3);
        System.out.println(p);
        System.out.println(q);

        // Point объявлен как sealed ... permits Point3D, других наследников быть не может.
        // Не компилируется: class is not allowed to extend sealed class: Point
        //
        //   class Point4D extends Point { ... }
        Point asParent = q;     // Point3D можно использовать как Point
        System.out.println("Как Point: x=" + asParent.getX() + ", y=" + asParent.getY());
    }
}
