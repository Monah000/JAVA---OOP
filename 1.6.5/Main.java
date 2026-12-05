public class Main {
    public static void main(String[] args) {
        Gun gun = new Gun(7);
        gun.load(3);
        for (int i = 0; i < 5; i++) {
            gun.shoot();
        }
        int surplus = gun.load(8);
        System.out.println("Не поместилось: " + surplus + ", заряжено: " + gun.getAmmo());
        gun.shoot();
        gun.shoot();
        System.out.println("Разряжено: " + gun.unload() + ", заряжен: " + gun.isLoaded());
        gun.shoot();

        try {
            gun.load(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
