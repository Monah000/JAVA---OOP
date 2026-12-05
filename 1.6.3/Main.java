public class Main {
    public static void main(String[] args) {
        Square square = new Square(1, 1, 10);
        System.out.println(square + ", сторона: " + square.getSide());
        square.setSide(20);
        System.out.println(square);

        try {
            square.setSide(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            square.setSide(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            new Square(0, 0, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании: " + e.getMessage());
        }

        // Точка копируется: изменение исходной точки не затрагивает квадрат
        Point p = new Point(0, 0);
        Square s2 = new Square(p, 5);
        p.setX(100);
        System.out.println(s2);
    }
}
