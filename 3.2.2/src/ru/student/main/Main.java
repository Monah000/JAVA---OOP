package ru.student.main;

import ru.student.weapons.Gun;

public class Main {
    public static void main(String[] args) {
        Gun gun = new Gun(7);
        gun.load(3);
        for (int i = 0; i < 5; i++) {
            gun.shoot();
        }
        System.out.println("Не поместилось: " + gun.load(8));
        gun.shoot();
        gun.shoot();
        System.out.println("Разряжено: " + gun.unload());
        gun.shoot();
    }
}
