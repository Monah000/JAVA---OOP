public class Main {
    public static void main(String[] args) {
        Person lev = new Person("Лев");
        Person sergey = new Person(lev, new Name("Сергей", "Пушкин"));
        Person alexander = new Person(sergey, "Александр");

        System.out.println(alexander);
        System.out.println("Отец: " + alexander.getFather());
        System.out.println("Имя (объект Name): " + alexander.getName());
        System.out.println("Дед: " + alexander.getFather().getFather());
        // Отца задать после создания нельзя: поле final, сеттера нет.
    }
}
