public class Main {
    public static void main(String[] args) {
        Automat auto = new Automat(10, 3);        // обойма 10, 3 выстрела в секунду
        auto.load(10);
        System.out.println("Один вызов (очередь из 3):");
        auto.shoot();
        System.out.println("Две секунды (6 выстрелов), остаток патронов 7 -> 1:");
        auto.shoot(2);
        System.out.println("Патронов осталось: " + auto.getAmmo());
        System.out.println("Ещё секунда: Бах + Клац + Клац");
        auto.shoot();

        Automat byDefault = new Automat();
        System.out.println("По умолчанию: скорострельность " + byDefault.getRate() + ", вместимость " + byDefault.getMaxAmmo());
        Automat half = new Automat(20);
        System.out.println("Обойма 20: скорострельность " + half.getRate());

        try {
            new Automat(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
