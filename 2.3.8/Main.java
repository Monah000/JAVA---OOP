public class Main {
    public static void main(String[] args) {
        Shooter unarmed = new Shooter("Безоружный");
        Shooter pistolero = new Shooter("Пистолетчик");
        Shooter gunner = new Shooter("Автоматчик");

        Gun gun = new Gun(6);
        gun.load(6);
        pistolero.setWeapon(gun);

        Automat automat = new Automat(30, 3);
        automat.load(30);
        gunner.setWeapon(automat);

        unarmed.shoot();
        pistolero.shoot();
        gunner.shoot();
    }
}
