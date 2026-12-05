public class Main {
    public static void main(String[] args) {
        Weapon weapon = new Gun(7);          // Gun теперь Weapon
        weapon.load(3);
        for (int i = 0; i < 5; i++) {
            weapon.shoot();
        }
        System.out.println("Не поместилось: " + weapon.load(8));
        weapon.shoot();
        weapon.shoot();
        Gun gun = (Gun) weapon;
        System.out.println("Разряжено: " + gun.unload());
        gun.shoot();
        // new Weapon(1) не компилируется: класс абстрактный
    }
}
