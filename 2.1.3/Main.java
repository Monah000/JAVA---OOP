public class Main {
    public static void main(String[] args) {
        City a = new TwoWayCity("A");
        City b = new TwoWayCity("B");
        City c = new TwoWayCity("C");

        a.addRoad(b, 10);
        b.addRoad(c, 20);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        a.addRoad(b, 15);           // обновление стоимости - в обе стороны
        System.out.println(a + " | " + b);

        a.removeRoad(b);            // удаление - тоже в обе стороны
        System.out.println(a + " | " + b);

        // можно создать с заранее заданными дорогами
        java.util.Map<City, Integer> roads = new java.util.LinkedHashMap<>();
        roads.put(b, 7);
        roads.put(c, 9);
        City d = new TwoWayCity("D", roads);
        System.out.println(d + " | " + b + " | " + c);
    }
}
