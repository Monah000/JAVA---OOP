package ru.student.weapons;

public class Automat extends Gun {
    private final int rate;   // выстрелов в секунду

    public Automat(int maxAmmo, int rate) {
        super(maxAmmo);
        if (rate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть положительной");
        }
        this.rate = rate;
    }

    /** Скорострельность равна половине обоймы. */
    public Automat(int maxAmmo) {
        this(maxAmmo, Math.max(1, maxAmmo / 2));
    }

    /** Скорострельность 30, вместимость 30. */
    public Automat() {
        this(30, 30);
    }

    public int getRate() {
        return rate;
    }

    /** Один вызов - очередь, равная скорострельности. */
    @Override
    public void shoot() {
        for (int i = 0; i < rate; i++) {
            super.shoot();
        }
    }

    public void shoot(int seconds) {
        for (int i = 0; i < seconds; i++) {
            shoot();
        }
    }
}
