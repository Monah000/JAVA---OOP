public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(1), new Square(3), new Rectangle(2, 5), new Triangle(3, 4, 5)};
        for (Shape s : shapes) {
            System.out.printf("%s: площадь %.3f%n", s, s.area());
        }
    }
}
