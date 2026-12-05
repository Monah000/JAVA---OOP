public class Main {
    public static void main(String[] args) {
        City moscow = new City("Москва");
        City tver = new City("Тверь");
        City spb = new City("Санкт-Петербург");

        moscow.addRoad(tver, 170);
        moscow.addRoad(spb, 700);
        System.out.println(moscow);

        moscow.addRoad(tver, 150);      // вторая дорога в Тверь обновляет стоимость
        System.out.println(moscow);

        tver.addRoad(spb, 520);
        System.out.println(tver);

        moscow.removeRoad(spb);
        System.out.println(moscow);

        // города можно создавать сразу с дорогами
        java.util.Map<City, Integer> roads = new java.util.LinkedHashMap<>();
        roads.put(moscow, 170);
        roads.put(spb, 520);
        City tver2 = new City("Тверь-2", roads);
        System.out.println(tver2);

        // снаружи изменить дороги нельзя
        try {
            moscow.getRoads().put(spb, 1);
        } catch (UnsupportedOperationException e) {
            System.out.println("getRoads() возвращает неизменяемую копию");
        }
    }
}
