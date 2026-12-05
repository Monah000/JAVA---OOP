package ru.student.weapons;

public class Gun extends Weapon {
    private final int maxAmmo;

    public Gun(int maxAmmo, int ammo) {
        super(ammo);
        if (maxAmmo <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        if (ammo > maxAmmo) {
            throw new IllegalArgumentException("Патронов больше, чем вместимость");
        }
        this.maxAmmo = maxAmmo;
    }

    public Gun(int maxAmmo) {
        this(maxAmmo, 0);
    }

    public Gun() {
        this(5, 5);
    }

    public int getMaxAmmo() { return maxAmmo; }
    public boolean isLoaded() { return ammo() > 0; }

    @Override
    public int load(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Отрицательного числа патронов быть не может: " + count);
        }
        int fit = Math.min(count, maxAmmo - ammo());
        super.load(fit);
        return count - fit;
    }

    /** Приватное поле родителя недоступно, поэтому патроны извлекаются по одному. */
    public int unload() {
        int result = ammo();
        while (getAmmo()) {
            // вынимаем патроны по одному
        }
        return result;
    }

    @Override
    public void shoot() {
        System.out.println(getAmmo() ? "Бах!" : "Клац!");
    }
}
