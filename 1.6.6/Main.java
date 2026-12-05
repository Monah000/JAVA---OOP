public class Main {
    public static void main(String[] args) {
        Point p = new Point(1, 1);
        Point q = new Point(5, 5);
        Line a = new Line(p, q);
        Line b = new Line(p, q);       // те же Точки передаются в две Линии

        p.setX(100);                   // исходная точка не влияет на линии
        System.out.println(a);
        System.out.println(b);

        a.getStart().setX(-50);        // полученная копия не влияет на линию
        System.out.println(a);

        a.setStart(new Point(0, 0));
        a.setEnd(3, 4);
        System.out.println(a + ", длина " + a.getLength());
        System.out.println(b + " (вторая линия не изменилась)");
        System.out.println("Начало a: " + a.getStart() + ", конец a: " + a.getEnd());
    }
}
