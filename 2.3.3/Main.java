public class Main {
    public static void main(String[] args) {
        double total = Areas.totalArea(new Circle(1), new Circle(2), new Square(2), new Square(3));
        // pi*1 + pi*4 + 4 + 9
        System.out.println("Общая площадь: " + total);
        System.out.println("Проверка: " + (5 * Math.PI + 13));
    }
}
